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
public final class RenewAccessRequestBody {
    @JsonProperty("duration_hours")
    private Integer durationHours;

    @JsonProperty("justification")
    private String justification;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RenewAccessRequestBody() {}

    private RenewAccessRequestBody(Builder builder) {
        this.durationHours = builder.durationHours;
        this.justification = builder.justification;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RenewAccessRequestBody}.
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
        builder.durationHours = durationHours;
        builder.justification = justification;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Hours the access lasts from the moment the renewal is applied, 1 to 720.
     *
     * @return the value, never null
     */
    public Integer durationHours() {
        return Utils.required(durationHours, "duration_hours");
    }

    /**
     * Why the access is still needed, 1 to 2000 characters. Shown to the approvers in the console;
     * never copied into an email or the audit log.
     *
     * @return the value, never null
     */
    public String justification() {
        return Utils.required(justification, "justification");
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
        RenewAccessRequestBody that = (RenewAccessRequestBody) o;
        return Objects.equals(durationHours, that.durationHours)
                && Objects.equals(justification, that.justification)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(durationHours, justification, additionalProperties);
    }

    @Override
    public String toString() {
        return "RenewAccessRequestBody{"
                + "durationHours="
                + durationHours
                + ", justification="
                + justification
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RenewAccessRequestBody}. */
    public static final class Builder {
        private Integer durationHours;
        private String justification;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Hours the access lasts from the moment the renewal is applied, 1 to 720.
         *
         * @param durationHours the value
         * @return this builder
         */
        public Builder durationHours(Integer durationHours) {
            this.durationHours = durationHours;
            return this;
        }

        /**
         * Why the access is still needed, 1 to 2000 characters. Shown to the approvers in the
         * console; never copied into an email or the audit log.
         *
         * @param justification the value
         * @return this builder
         */
        public Builder justification(String justification) {
            this.justification = justification;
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
         * The {@code RenewAccessRequestBody}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RenewAccessRequestBody build() {
            Utils.checkRequired(durationHours, "duration_hours");
            Utils.checkRequired(justification, "justification");
            return new RenewAccessRequestBody(this);
        }
    }

    /**
     * Parse {@code json} as {@code RenewAccessRequestBody}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static RenewAccessRequestBody fromJson(String json) {
        return Utils.parse(json, RenewAccessRequestBody.class);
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
