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
import java.util.UUID;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class EdgeActionResponse {
    @JsonProperty("cut")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<EdgeCut> cut = JsonField.missing();

    @JsonProperty("edge_id")
    private UUID edgeId;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private EdgeActionResponse() {}

    private EdgeActionResponse(Builder builder) {
        this.cut = builder.cut;
        this.edgeId = builder.edgeId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code EdgeActionResponse}.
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
        builder.cut = cut;
        builder.edgeId = edgeId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code cut} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<EdgeCut> cut() {
        return cut.asOptional();
    }

    /**
     * The {@code edge_id} property.
     *
     * @return the value, never null
     */
    public UUID edgeId() {
        return Utils.required(edgeId, "edge_id");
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
        EdgeActionResponse that = (EdgeActionResponse) o;
        return Objects.equals(cut, that.cut)
                && Objects.equals(edgeId, that.edgeId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cut, edgeId, additionalProperties);
    }

    @Override
    public String toString() {
        return "EdgeActionResponse{"
                + "cut="
                + cut
                + ", edgeId="
                + edgeId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link EdgeActionResponse}. */
    public static final class Builder {
        private JsonField<EdgeCut> cut = JsonField.missing();
        private UUID edgeId;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code cut} property.
         *
         * @param cut the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder cut(EdgeCut cut) {
            this.cut = JsonField.ofNullable(cut);
            return this;
        }

        /**
         * The {@code edge_id} property.
         *
         * @param edgeId the value
         * @return this builder
         */
        public Builder edgeId(UUID edgeId) {
            this.edgeId = edgeId;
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
         * The {@code EdgeActionResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public EdgeActionResponse build() {
            Utils.checkRequired(edgeId, "edge_id");
            return new EdgeActionResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code EdgeActionResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static EdgeActionResponse fromJson(String json) {
        return Utils.parse(json, EdgeActionResponse.class);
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
