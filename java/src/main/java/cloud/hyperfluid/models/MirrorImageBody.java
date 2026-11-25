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
 * One image to keep warm in a proxy's cache.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class MirrorImageBody {
    @JsonProperty("reference")
    private String reference;

    @JsonProperty("repository")
    private String repository;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private MirrorImageBody() {}

    private MirrorImageBody(Builder builder) {
        this.reference = builder.reference;
        this.repository = builder.repository;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code MirrorImageBody}.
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
        builder.reference = reference;
        builder.repository = repository;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Tag or digest to pre-sync (<code>16</code>, <code>sha256:...</code>).
     *
     * @return the value, never null
     */
    public String reference() {
        return Utils.required(reference, "reference");
    }

    /**
     * Repository path on the upstream (<code>library/postgres</code>).
     *
     * @return the value, never null
     */
    public String repository() {
        return Utils.required(repository, "repository");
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
        MirrorImageBody that = (MirrorImageBody) o;
        return Objects.equals(reference, that.reference)
                && Objects.equals(repository, that.repository)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(reference, repository, additionalProperties);
    }

    @Override
    public String toString() {
        return "MirrorImageBody{"
                + "reference="
                + reference
                + ", repository="
                + repository
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link MirrorImageBody}. */
    public static final class Builder {
        private String reference;
        private String repository;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Tag or digest to pre-sync (<code>16</code>, <code>sha256:...</code>).
         *
         * @param reference the value
         * @return this builder
         */
        public Builder reference(String reference) {
            this.reference = reference;
            return this;
        }

        /**
         * Repository path on the upstream (<code>library/postgres</code>).
         *
         * @param repository the value
         * @return this builder
         */
        public Builder repository(String repository) {
            this.repository = repository;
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
         * The {@code MirrorImageBody}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public MirrorImageBody build() {
            Utils.checkRequired(reference, "reference");
            Utils.checkRequired(repository, "repository");
            return new MirrorImageBody(this);
        }
    }

    /**
     * Parse {@code json} as {@code MirrorImageBody}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static MirrorImageBody fromJson(String json) {
        return Utils.parse(json, MirrorImageBody.class);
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
