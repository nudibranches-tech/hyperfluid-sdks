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
 * Whether transfers of this bucket can use the environment's transit space, and its windows. The
 * transit bucket's name is not a field: it is the platform's to pick.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ArchiveTransitInfo {
    @JsonProperty("available")
    private Boolean available;

    @JsonProperty("max_source_bytes")
    private Long maxSourceBytes;

    @JsonProperty("max_upload_bytes")
    private Long maxUploadBytes;

    @JsonProperty("retention_hours")
    private Integer retentionHours;

    @JsonProperty("unavailable_reason")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<TransitUnavailableReason> unavailableReason = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ArchiveTransitInfo() {}

    private ArchiveTransitInfo(Builder builder) {
        this.available = builder.available;
        this.maxSourceBytes = builder.maxSourceBytes;
        this.maxUploadBytes = builder.maxUploadBytes;
        this.retentionHours = builder.retentionHours;
        this.unavailableReason = builder.unavailableReason;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ArchiveTransitInfo}.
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
        builder.available = available;
        builder.maxSourceBytes = maxSourceBytes;
        builder.maxUploadBytes = maxUploadBytes;
        builder.retentionHours = retentionHours;
        builder.unavailableReason = unavailableReason;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code available} property.
     *
     * @return the value, never null
     */
    public Boolean available() {
        return Utils.required(available, "available");
    }

    /**
     * The source bytes one export may read.
     *
     * @return the value, never null
     */
    public Long maxSourceBytes() {
        return Utils.required(maxSourceBytes, "max_source_bytes");
    }

    /**
     * The size of one transit upload.
     *
     * @return the value, never null
     */
    public Long maxUploadBytes() {
        return Utils.required(maxUploadBytes, "max_upload_bytes");
    }

    /**
     * How long a completed transit export can be downloaded.
     *
     * @return the value, never null
     */
    public Integer retentionHours() {
        return Utils.required(retentionHours, "retention_hours");
    }

    /**
     * The {@code unavailable_reason} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<TransitUnavailableReason> unavailableReason() {
        return unavailableReason.asOptional();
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
        ArchiveTransitInfo that = (ArchiveTransitInfo) o;
        return Objects.equals(available, that.available)
                && Objects.equals(maxSourceBytes, that.maxSourceBytes)
                && Objects.equals(maxUploadBytes, that.maxUploadBytes)
                && Objects.equals(retentionHours, that.retentionHours)
                && Objects.equals(unavailableReason, that.unavailableReason)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                available,
                maxSourceBytes,
                maxUploadBytes,
                retentionHours,
                unavailableReason,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ArchiveTransitInfo{"
                + "available="
                + available
                + ", maxSourceBytes="
                + maxSourceBytes
                + ", maxUploadBytes="
                + maxUploadBytes
                + ", retentionHours="
                + retentionHours
                + ", unavailableReason="
                + unavailableReason
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ArchiveTransitInfo}. */
    public static final class Builder {
        private Boolean available;
        private Long maxSourceBytes;
        private Long maxUploadBytes;
        private Integer retentionHours;
        private JsonField<TransitUnavailableReason> unavailableReason = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code available} property.
         *
         * @param available the value
         * @return this builder
         */
        public Builder available(Boolean available) {
            this.available = available;
            return this;
        }

        /**
         * The source bytes one export may read.
         *
         * @param maxSourceBytes the value
         * @return this builder
         */
        public Builder maxSourceBytes(Long maxSourceBytes) {
            this.maxSourceBytes = maxSourceBytes;
            return this;
        }

        /**
         * The size of one transit upload.
         *
         * @param maxUploadBytes the value
         * @return this builder
         */
        public Builder maxUploadBytes(Long maxUploadBytes) {
            this.maxUploadBytes = maxUploadBytes;
            return this;
        }

        /**
         * How long a completed transit export can be downloaded.
         *
         * @param retentionHours the value
         * @return this builder
         */
        public Builder retentionHours(Integer retentionHours) {
            this.retentionHours = retentionHours;
            return this;
        }

        /**
         * The {@code unavailable_reason} property.
         *
         * @param unavailableReason the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder unavailableReason(TransitUnavailableReason unavailableReason) {
            this.unavailableReason = JsonField.ofNullable(unavailableReason);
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
         * The {@code ArchiveTransitInfo}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ArchiveTransitInfo build() {
            Utils.checkRequired(available, "available");
            Utils.checkRequired(maxSourceBytes, "max_source_bytes");
            Utils.checkRequired(maxUploadBytes, "max_upload_bytes");
            Utils.checkRequired(retentionHours, "retention_hours");
            return new ArchiveTransitInfo(this);
        }
    }

    /**
     * Parse {@code json} as {@code ArchiveTransitInfo}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ArchiveTransitInfo fromJson(String json) {
        return Utils.parse(json, ArchiveTransitInfo.class);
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
