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
public final class ScmRepositoryAccess {
    @JsonProperty("access")
    private ScmRepoAccess access;

    @JsonProperty("dir")
    private String dir;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ScmRepositoryAccess() {}

    private ScmRepositoryAccess(Builder builder) {
        this.access = builder.access;
        this.dir = builder.dir;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ScmRepositoryAccess}.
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
        builder.access = access;
        builder.dir = dir;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code access} property.
     *
     * @return the value, never null
     */
    public ScmRepoAccess access() {
        return Utils.required(access, "access");
    }

    /**
     * Clone directory, as returned by <code>GET …/repositories</code>.
     *
     * @return the value, never null
     */
    public String dir() {
        return Utils.required(dir, "dir");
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
        ScmRepositoryAccess that = (ScmRepositoryAccess) o;
        return Objects.equals(access, that.access)
                && Objects.equals(dir, that.dir)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(access, dir, additionalProperties);
    }

    @Override
    public String toString() {
        return "ScmRepositoryAccess{"
                + "access="
                + access
                + ", dir="
                + dir
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ScmRepositoryAccess}. */
    public static final class Builder {
        private ScmRepoAccess access;
        private String dir;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code access} property.
         *
         * @param access the value
         * @return this builder
         */
        public Builder access(ScmRepoAccess access) {
            this.access = access;
            return this;
        }

        /**
         * Clone directory, as returned by <code>GET …/repositories</code>.
         *
         * @param dir the value
         * @return this builder
         */
        public Builder dir(String dir) {
            this.dir = dir;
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
         * The {@code ScmRepositoryAccess}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ScmRepositoryAccess build() {
            Utils.checkRequired(access, "access");
            Utils.checkRequired(dir, "dir");
            return new ScmRepositoryAccess(this);
        }
    }

    /**
     * Parse {@code json} as {@code ScmRepositoryAccess}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ScmRepositoryAccess fromJson(String json) {
        return Utils.parse(json, ScmRepositoryAccess.class);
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
