package edu.ccrm.domain;

public interface Persistable {
    String getId();

    default String storageKeyPrefix() { return "GEN"; }

    default String storageKey() { return storageKeyPrefix() + ":" + getId(); }
}


