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
public final class UpdateDataDockRequest {
    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("kind")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UpdateDataDockRequestKind> kind = JsonField.missing();

    @JsonProperty("refresh_interval")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> refreshInterval = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UpdateDataDockRequest() {}

    private UpdateDataDockRequest(Builder builder) {
        this.description = builder.description;
        this.kind = builder.kind;
        this.refreshInterval = builder.refreshInterval;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UpdateDataDockRequest}.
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
        builder.description = description;
        builder.kind = kind;
        builder.refreshInterval = refreshInterval;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code description} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> description() {
        return description.asOptional();
    }

    /**
     * The {@code kind} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UpdateDataDockRequestKind> kind() {
        return kind.asOptional();
    }

    /**
     * The {@code refresh_interval} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> refreshInterval() {
        return refreshInterval.asOptional();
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
        UpdateDataDockRequest that = (UpdateDataDockRequest) o;
        return Objects.equals(description, that.description)
                && Objects.equals(kind, that.kind)
                && Objects.equals(refreshInterval, that.refreshInterval)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(description, kind, refreshInterval, additionalProperties);
    }

    @Override
    public String toString() {
        return "UpdateDataDockRequest{"
                + "description="
                + description
                + ", kind="
                + kind
                + ", refreshInterval="
                + refreshInterval
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link UpdateDataDockRequest}. */
    public static final class Builder {
        private JsonField<String> description = JsonField.missing();
        private JsonField<UpdateDataDockRequestKind> kind = JsonField.missing();
        private JsonField<Integer> refreshInterval = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code description} property.
         *
         * @param description the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder description(String description) {
            this.description = JsonField.ofNullable(description);
            return this;
        }

        /**
         * The {@code kind} property.
         *
         * @param kind the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder kind(UpdateDataDockRequestKind kind) {
            this.kind = JsonField.ofNullable(kind);
            return this;
        }

        /**
         * The {@code refresh_interval} property.
         *
         * @param refreshInterval the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder refreshInterval(Integer refreshInterval) {
            this.refreshInterval = JsonField.ofNullable(refreshInterval);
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
         * The {@code UpdateDataDockRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UpdateDataDockRequest build() {
            return new UpdateDataDockRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code UpdateDataDockRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static UpdateDataDockRequest fromJson(String json) {
        return Utils.parse(json, UpdateDataDockRequest.class);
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
