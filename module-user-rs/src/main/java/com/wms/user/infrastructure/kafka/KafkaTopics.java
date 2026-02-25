package com.wms.user.infrastructure.kafka;

public final class KafkaTopics {

    private KafkaTopics() {}

    public static final String ACTIVITY_LOG = "wms.activity.log";
    public static final String USER_EVENTS   = "wms.user.events";
}