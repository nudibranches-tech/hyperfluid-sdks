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
import java.util.UUID;

/**
 * Your own open request for the access a check asks about.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class OpenRequestRefView {
    @JsonProperty("approvals")
    private Integer approvals;

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("required")
    private Integer required;

    @JsonProperty("state")
    private RequestState state;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private OpenRequestRefView() {}

    private OpenRequestRefView(Builder builder) {
        this.approvals = builder.approvals;
        this.id = builder.id;
        this.required = builder.required;
        this.state = builder.state;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code OpenRequestRefView}.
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
        builder.approvals = approvals;
        builder.id = id;
        builder.required = required;
        builder.state = state;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Approvals recorded so far.
     *
     * @return the value, never null
     */
    public Integer approvals() {
        return Utils.required(approvals, "approvals");
    }

    /**
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public UUID id() {
        return Utils.required(id, "id");
    }

    /**
     * Approvals the rule asks for now.
     *
     * @return the value, never null
     */
    public Integer required() {
        return Utils.required(required, "required");
    }

    /**
     * The {@code state} property.
     *
     * @return the value, never null
     */
    public RequestState state() {
        return Utils.required(state, "state");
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
        OpenRequestRefView that = (OpenRequestRefView) o;
        return Objects.equals(approvals, that.approvals)
                && Objects.equals(id, that.id)
                && Objects.equals(required, that.required)
                && Objects.equals(state, that.state)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(approvals, id, required, state, additionalProperties);
    }

    @Override
    public String toString() {
        return "OpenRequestRefView{"
                + "approvals="
                + approvals
                + ", id="
                + id
                + ", required="
                + required
                + ", state="
                + state
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link OpenRequestRefView}. */
    public static final class Builder {
        private Integer approvals;
        private UUID id;
        private Integer required;
        private RequestState state;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Approvals recorded so far.
         *
         * @param approvals the value
         * @return this builder
         */
        public Builder approvals(Integer approvals) {
            this.approvals = approvals;
            return this;
        }

        /**
         * The {@code id} property.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(UUID id) {
            this.id = id;
            return this;
        }

        /**
         * Approvals the rule asks for now.
         *
         * @param required the value
         * @return this builder
         */
        public Builder required(Integer required) {
            this.required = required;
            return this;
        }

        /**
         * The {@code state} property.
         *
         * @param state the value
         * @return this builder
         */
        public Builder state(RequestState state) {
            this.state = state;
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
         * The {@code OpenRequestRefView}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public OpenRequestRefView build() {
            Utils.checkRequired(approvals, "approvals");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(required, "required");
            Utils.checkRequired(state, "state");
            return new OpenRequestRefView(this);
        }
    }

    /**
     * Parse {@code json} as {@code OpenRequestRefView}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static OpenRequestRefView fromJson(String json) {
        return Utils.parse(json, OpenRequestRefView.class);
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
