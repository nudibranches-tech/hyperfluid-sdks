// This file is @generated
package cloud.hyperfluid.models;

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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RefreshDataDocksResponse {
    @JsonProperty("message")
    private String message;

    @JsonProperty("refreshed_count")
    private Integer refreshedCount;

    @JsonProperty("total_count")
    private Integer totalCount;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RefreshDataDocksResponse() {}

    private RefreshDataDocksResponse(Builder builder) {
        this.message = builder.message;
        this.refreshedCount = builder.refreshedCount;
        this.totalCount = builder.totalCount;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RefreshDataDocksResponse}.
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
        builder.message = message;
        builder.refreshedCount = refreshedCount;
        builder.totalCount = totalCount;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code message} property.
     *
     * @return the value, never null
     */
    public String message() {
        return Utils.required(message, "message");
    }

    /**
     * The {@code refreshed_count} property.
     *
     * @return the value, never null
     */
    public Integer refreshedCount() {
        return Utils.required(refreshedCount, "refreshed_count");
    }

    /**
     * The {@code total_count} property.
     *
     * @return the value, never null
     */
    public Integer totalCount() {
        return Utils.required(totalCount, "total_count");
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
        RefreshDataDocksResponse that = (RefreshDataDocksResponse) o;
        return Objects.equals(message, that.message)
                && Objects.equals(refreshedCount, that.refreshedCount)
                && Objects.equals(totalCount, that.totalCount)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(message, refreshedCount, totalCount, additionalProperties);
    }

    @Override
    public String toString() {
        return "RefreshDataDocksResponse{"
                + "message="
                + message
                + ", refreshedCount="
                + refreshedCount
                + ", totalCount="
                + totalCount
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RefreshDataDocksResponse}. */
    public static final class Builder {
        private String message;
        private Integer refreshedCount;
        private Integer totalCount;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code message} property.
         *
         * @param message the value
         * @return this builder
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * The {@code refreshed_count} property.
         *
         * @param refreshedCount the value
         * @return this builder
         */
        public Builder refreshedCount(Integer refreshedCount) {
            this.refreshedCount = refreshedCount;
            return this;
        }

        /**
         * The {@code total_count} property.
         *
         * @param totalCount the value
         * @return this builder
         */
        public Builder totalCount(Integer totalCount) {
            this.totalCount = totalCount;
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
         * The {@code RefreshDataDocksResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RefreshDataDocksResponse build() {
            Utils.checkRequired(message, "message");
            Utils.checkRequired(refreshedCount, "refreshed_count");
            Utils.checkRequired(totalCount, "total_count");
            return new RefreshDataDocksResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code RefreshDataDocksResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static RefreshDataDocksResponse fromJson(String json) {
        return Utils.parse(json, RefreshDataDocksResponse.class);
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
