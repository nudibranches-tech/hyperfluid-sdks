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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SyncImageSourceResponse {
    @JsonProperty("downgrade_available")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<DowngradeOffer> downgradeAvailable = JsonField.missing();

    @JsonProperty("requested_at")
    private String requestedAt;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SyncImageSourceResponse() {}

    private SyncImageSourceResponse(Builder builder) {
        this.downgradeAvailable = builder.downgradeAvailable;
        this.requestedAt = builder.requestedAt;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SyncImageSourceResponse}.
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
        builder.downgradeAvailable = downgradeAvailable;
        builder.requestedAt = requestedAt;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code downgrade_available} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<DowngradeOffer> downgradeAvailable() {
        return downgradeAvailable.asOptional();
    }

    /**
     * Identifies the sync request, compared with <code>lastObservedSyncRequestedAt</code> to know
     * that it was handled.
     *
     * @return the value, never null
     */
    public String requestedAt() {
        return Utils.required(requestedAt, "requested_at");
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
        SyncImageSourceResponse that = (SyncImageSourceResponse) o;
        return Objects.equals(downgradeAvailable, that.downgradeAvailable)
                && Objects.equals(requestedAt, that.requestedAt)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(downgradeAvailable, requestedAt, additionalProperties);
    }

    @Override
    public String toString() {
        return "SyncImageSourceResponse{"
                + "downgradeAvailable="
                + downgradeAvailable
                + ", requestedAt="
                + requestedAt
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SyncImageSourceResponse}. */
    public static final class Builder {
        private JsonField<DowngradeOffer> downgradeAvailable = JsonField.missing();
        private String requestedAt;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code downgrade_available} property.
         *
         * @param downgradeAvailable the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder downgradeAvailable(DowngradeOffer downgradeAvailable) {
            this.downgradeAvailable = JsonField.ofNullable(downgradeAvailable);
            return this;
        }

        /**
         * Identifies the sync request, compared with <code>lastObservedSyncRequestedAt</code> to
         * know that it was handled.
         *
         * @param requestedAt the value
         * @return this builder
         */
        public Builder requestedAt(String requestedAt) {
            this.requestedAt = requestedAt;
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
         * The {@code SyncImageSourceResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SyncImageSourceResponse build() {
            Utils.checkRequired(requestedAt, "requested_at");
            return new SyncImageSourceResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code SyncImageSourceResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static SyncImageSourceResponse fromJson(String json) {
        return Utils.parse(json, SyncImageSourceResponse.class);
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
