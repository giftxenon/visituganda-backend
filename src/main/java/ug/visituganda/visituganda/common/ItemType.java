package ug.visituganda.visituganda.common;

/** One value per use case. Stored on every image so all use cases share one image table. */
public enum ItemType {
    CAR,          // reserved: cars still use their own CarImage table for now
    ROOM,
    PARTNER,
    TAXI,
    ATTRACTION
}
