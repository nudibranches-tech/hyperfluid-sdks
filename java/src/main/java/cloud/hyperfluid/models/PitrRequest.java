// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.JsonField;
import cloud.hyperfluid.internal.Utils;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * Opt in to point-in-time recovery, and choose how tight it is.
 *
 * <p>PostgreSQL ships its write-ahead log to object storage one 16 MiB segment at a time, and a
 * segment is archived only when it fills or when a timer forces a switch. The interval is therefore
 * the worst-case recovery point objective for an *idle* database — a busy one fills segments and
 * ships faster on its own.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PitrRequest {
    @JsonProperty("archive_interval_seconds")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> archiveIntervalSeconds = JsonField.missing();

    @JsonProperty("enabled")
    private Boolean enabled;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PitrRequest() {}

    private PitrRequest(Builder builder) {
        this.archiveIntervalSeconds = builder.archiveIntervalSeconds;
        this.enabled = builder.enabled;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PitrRequest}.
     *
     * @return a new builder
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * A builder starting from this value.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.archiveIntervalSeconds = archiveIntervalSeconds;
        builder.enabled = enabled;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Seconds between forced WAL segment switches. Absent takes the platform's recommended
     * interval, resolved when the cluster is reconciled rather than frozen into the resource now.
     *
     * <p>On a PATCH the three states differ: absent keeps whatever interval the database already
     * pins, <code>null</code> clears that pin back to the platform's recommended interval (the
     * resource then carries no interval at all), and a number pins it. On create, <code>null</code>
     * and absent are the same thing.
     *
     * <p>Five minutes is the recommended floor, not the enforced one: a shorter interval is a
     * legitimate choice for a database whose writes are worth more than the segments. One minute is
     * the hard floor, because below it the cost of near-empty segments lands on the shared object
     * store rather than on the database that chose it.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> archiveIntervalSeconds() {
        return archiveIntervalSeconds.asOptional();
    }

    /**
     * Keep a bounded recovery point objective. <code>false</code> does not stop WAL archiving —
     * nothing can, while a backup target is attached, because a base backup is not consistent
     * without it. It drops the forced segment switch, so WAL ships only when a segment fills: the
     * database stays restorable to its backups and to whatever WAL happened to fill, but an idle
     * hour may not be recoverable. That trades a guarantee for the 16 MiB PUT a forced switch costs
     * every interval.
     *
     * @return the value, never null
     */
    public Boolean enabled() {
        return Utils.required(enabled, "enabled");
    }

    /**
     * Properties this version of the SDK does not know, kept as received and sent back.
     *
     * @return the properties by name, unmodifiable
     */
    public Map<String, JsonNode> additionalProperties() {
        return Collections.unmodifiableMap(additionalProperties);
    }

    @JsonAnyGetter
    private Map<String, JsonNode> anyProperties() {
        return additionalProperties;
    }

    @JsonAnySetter
    private void putAnyProperty(String name, JsonNode value) {
        additionalProperties.put(name, value);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        PitrRequest that = (PitrRequest) o;
        return Objects.equals(archiveIntervalSeconds, that.archiveIntervalSeconds)
                && Objects.equals(enabled, that.enabled)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(archiveIntervalSeconds, enabled, additionalProperties);
    }

    @Override
    public String toString() {
        return "PitrRequest{"
                + "archiveIntervalSeconds="
                + archiveIntervalSeconds
                + ", enabled="
                + enabled
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PitrRequest}. */
    public static final class Builder {
        private JsonField<Integer> archiveIntervalSeconds = JsonField.missing();
        private Boolean enabled;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Seconds between forced WAL segment switches. Absent takes the platform's recommended
         * interval, resolved when the cluster is reconciled rather than frozen into the resource
         * now.
         *
         * <p>On a PATCH the three states differ: absent keeps whatever interval the database
         * already pins, <code>null</code> clears that pin back to the platform's recommended
         * interval (the resource then carries no interval at all), and a number pins it. On create,
         * <code>null</code> and absent are the same thing.
         *
         * <p>Five minutes is the recommended floor, not the enforced one: a shorter interval is a
         * legitimate choice for a database whose writes are worth more than the segments. One
         * minute is the hard floor, because below it the cost of near-empty segments lands on the
         * shared object store rather than on the database that chose it.
         *
         * @param archiveIntervalSeconds the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder archiveIntervalSeconds(Integer archiveIntervalSeconds) {
            this.archiveIntervalSeconds = JsonField.ofNullable(archiveIntervalSeconds);
            return this;
        }

        /**
         * Keep a bounded recovery point objective. <code>false</code> does not stop WAL archiving —
         * nothing can, while a backup target is attached, because a base backup is not consistent
         * without it. It drops the forced segment switch, so WAL ships only when a segment fills:
         * the database stays restorable to its backups and to whatever WAL happened to fill, but an
         * idle hour may not be recoverable. That trades a guarantee for the 16 MiB PUT a forced
         * switch costs every interval.
         *
         * @param enabled the value
         * @return this builder
         */
        public Builder enabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }

        /**
         * A property the SDK does not know, sent along.
         *
         * @param name the property name
         * @param value the JSON value
         * @return this builder
         */
        public Builder putAdditionalProperty(String name, JsonNode value) {
            additionalProperties.put(name, value);
            return this;
        }

        /**
         * Properties the SDK does not know, sent along.
         *
         * @param additionalProperties the properties by name
         * @return this builder
         */
        public Builder putAllAdditionalProperties(Map<String, JsonNode> additionalProperties) {
            this.additionalProperties.putAll(additionalProperties);
            return this;
        }

        /**
         * Leaves out a property the SDK does not know.
         *
         * @param name the property name
         * @return this builder
         */
        public Builder removeAdditionalProperty(String name) {
            additionalProperties.remove(name);
            return this;
        }

        /**
         * The {@code PitrRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PitrRequest build() {
            Utils.checkRequired(enabled, "enabled");
            return new PitrRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code PitrRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PitrRequest fromJson(String json) {
        return Utils.parse(json, PitrRequest.class);
    }

    /**
     * This value as JSON.
     *
     * @return the JSON text
     */
    public String toJson() {
        return Utils.json(this);
    }
}
