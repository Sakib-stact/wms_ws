#!/usr/bin/env bash
# ============================================================
#  WMS — Build Docker Images & Export TAR
#
#  Run from project root:
#    chmod +x docker/build-images.sh
#    ./docker/build-images.sh
#
#  What this does:
#    1. Builds all JARs via Gradle wrapper
#    2. Builds Docker images
#    3. Exports a single .tar for devops
# ============================================================
set -euo pipefail

# ── Config ───────────────────────────────────────────────────
PROJECT_ROOT="$(cd "$(dirname "$0")/.." && pwd)"
DOCKER_DIR="$PROJECT_ROOT/docker"
TAG="${IMAGE_TAG:-latest}"
DATE_TAG="$(date +%Y%m%d-%H%M)"
TAR_FILE="$DOCKER_DIR/wms-images-${DATE_TAG}.tar"

IMAGES=(
  "wms/auth-as:$TAG"
  "wms/user-rs:$TAG"
  "wms/setup-rs:$TAG"
  "wms/audit-rs:$TAG"
  "wms/notification-rs:$TAG"
  "wms/warehouse-rs:$TAG"
  "wms/report-rs:$TAG"
  "wms/gateway-gs:$TAG"
)

# ── Helper ───────────────────────────────────────────────────
log()  { echo "[$(date +%H:%M:%S)] $1"; }
ok()   { echo "[$(date +%H:%M:%S)] ✔ $1"; }

# ── Step 1: Gradle Build ─────────────────────────────────────
log "Building JARs..."
cd "$PROJECT_ROOT"
./gradlew clean build -x test --parallel
ok "All JARs built"

# ── Step 2: Docker Build ─────────────────────────────────────
log "Building Docker images..."
cd "$PROJECT_ROOT"

docker build --no-cache -f module-auth-as/Dockerfile          -t "wms/auth-as:$TAG"          module-auth-as/          && ok "wms/auth-as"
docker build --no-cache -f module-user-rs/Dockerfile           -t "wms/user-rs:$TAG"          module-user-rs/          && ok "wms/user-rs"
docker build --no-cache -f module-setup-rs/Dockerfile          -t "wms/setup-rs:$TAG"         module-setup-rs/         && ok "wms/setup-rs"
docker build --no-cache -f module-audit-rs/Dockerfile          -t "wms/audit-rs:$TAG"         module-audit-rs/         && ok "wms/audit-rs"
docker build --no-cache -f module-notification-rs/Dockerfile   -t "wms/notification-rs:$TAG"  module-notification-rs/  && ok "wms/notification-rs"
docker build --no-cache -f module-warehouse-rs/Dockerfile      -t "wms/warehouse-rs:$TAG"     module-warehouse-rs/     && ok "wms/warehouse-rs"
docker build --no-cache -f module-report-rs/Dockerfile         -t "wms/report-rs:$TAG"        module-report-rs/        && ok "wms/report-rs"
docker build --no-cache -f module-gateway-gs/Dockerfile        -t "wms/gateway-gs:$TAG"       module-gateway-gs/       && ok "wms/gateway-gs"
# ── Step 3: Export TAR ───────────────────────────────────────
log "Exporting images to TAR..."
docker save "${IMAGES[@]}" -o "$TAR_FILE"
ok "TAR: $TAR_FILE ($(du -sh "$TAR_FILE" | cut -f1))"

# ── Done ─────────────────────────────────────────────────────
echo ""
echo "═══════════════════════════════════════════"
echo "  Build complete!"
echo "═══════════════════════════════════════════"
echo ""
echo "  Local dev:"
echo "    cd docker && docker compose up -d"
echo ""
echo "  Give devops:"
echo "    $TAR_FILE"
echo "    docker/docker-compose.yml"
echo "    docker/.env  (edit credentials first)"
echo "═══════════════════════════════════════════"