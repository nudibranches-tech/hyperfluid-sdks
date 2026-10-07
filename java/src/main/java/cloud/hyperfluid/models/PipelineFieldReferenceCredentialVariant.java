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

/**
 * A credential the row is *about* but must never carry: where it lives, never what it is (#3691,
 * #4002, #4237).
 *
 * <p>The row's <code>value</code> is empty for this kind — there is deliberately nothing to show —
 * and the console renders the sentence for [<code>CredentialLocation</code>] from its own locale
 * file. #4002 put those sentences in <code>value</code> as backend-authored English, which an
 * i18next console rendered verbatim; a discriminator is what the console can actually translate,
 * and it does not grow a fourth hardcoded sentence the next time a credential takes this path.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PipelineFieldReferenceCredentialVariant {
    @JsonProperty("kind")
    private String kind = "credential";

    @JsonProperty("location")
    private CredentialLocation location;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PipelineFieldReferenceCredentialVariant() {}

    private PipelineFieldReferenceCredentialVariant(Builder builder) {
        this.kind = builder.kind;
        this.location = builder.location;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PipelineFieldReferenceCredentialVariant}.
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
        builder.kind = kind;
        builder.location = location;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code kind} property.
     *
     * @return the value, never null
     */
    public String kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * The {@code location} property.
     *
     * @return the value, never null
     */
    public CredentialLocation location() {
        return Utils.required(location, "location");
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
        PipelineFieldReferenceCredentialVariant that = (PipelineFieldReferenceCredentialVariant) o;
        return Objects.equals(kind, that.kind)
                && Objects.equals(location, that.location)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(kind, location, additionalProperties);
    }

    @Override
    public String toString() {
        return "PipelineFieldReferenceCredentialVariant{"
                + "kind="
                + kind
                + ", location="
                + location
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PipelineFieldReferenceCredentialVariant}. */
    public static final class Builder {
        private String kind = "credential";
        private CredentialLocation location;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code kind} property.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(String kind) {
            this.kind = kind;
            return this;
        }

        /**
         * The {@code location} property.
         *
         * @param location the value
         * @return this builder
         */
        public Builder location(CredentialLocation location) {
            this.location = location;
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
         * The {@code PipelineFieldReferenceCredentialVariant}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PipelineFieldReferenceCredentialVariant build() {
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(location, "location");
            return new PipelineFieldReferenceCredentialVariant(this);
        }
    }

    /**
     * Parse {@code json} as {@code PipelineFieldReferenceCredentialVariant}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PipelineFieldReferenceCredentialVariant fromJson(String json) {
        return Utils.parse(json, PipelineFieldReferenceCredentialVariant.class);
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
