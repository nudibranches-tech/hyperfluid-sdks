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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * What the Design tab reads: a Release (and where it runs) or a Spec version, the commit its Spec
 * is read at, and the Build its renders come from. "Build b-6555fc3 · Release 2 · Production".
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DesignSource {
    @JsonProperty("build")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<DesignBuild> build_ = JsonField.missing();

    @JsonProperty("commit_sha")
    private String commitSha;

    @JsonProperty("places")
    private List<DeploymentPlace> places;

    @JsonProperty("release")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ReleaseRef> release = JsonField.missing();

    @JsonProperty("version")
    private Integer version;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DesignSource() {}

    private DesignSource(Builder builder) {
        this.build_ = builder.build_;
        this.commitSha = builder.commitSha;
        this.places = Utils.copyList(builder.places);
        this.release = builder.release;
        this.version = builder.version;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DesignSource}.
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
        builder.build_ = build_;
        builder.commitSha = commitSha;
        builder.places = Utils.mutableList(places);
        builder.release = release;
        builder.version = version;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code build} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<DesignBuild> build_() {
        return build_.asOptional();
    }

    /**
     * The {@code commit_sha} property.
     *
     * @return the value, never null
     */
    public String commitSha() {
        return Utils.required(commitSha, "commit_sha");
    }

    /**
     * Where that release runs now.
     *
     * @return the value, never null
     */
    public List<DeploymentPlace> places() {
        return Utils.required(places, "places");
    }

    /**
     * The {@code release} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ReleaseRef> release() {
        return release.asOptional();
    }

    /**
     * The Spec version the Screens are read at.
     *
     * @return the value, never null
     */
    public Integer version() {
        return Utils.required(version, "version");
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
        DesignSource that = (DesignSource) o;
        return Objects.equals(build_, that.build_)
                && Objects.equals(commitSha, that.commitSha)
                && Objects.equals(places, that.places)
                && Objects.equals(release, that.release)
                && Objects.equals(version, that.version)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(build_, commitSha, places, release, version, additionalProperties);
    }

    @Override
    public String toString() {
        return "DesignSource{"
                + "build_="
                + build_
                + ", commitSha="
                + commitSha
                + ", places="
                + places
                + ", release="
                + release
                + ", version="
                + version
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DesignSource}. */
    public static final class Builder {
        private JsonField<DesignBuild> build_ = JsonField.missing();
        private String commitSha;
        private List<DeploymentPlace> places;
        private JsonField<ReleaseRef> release = JsonField.missing();
        private Integer version;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code build} property.
         *
         * @param build_ the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder build_(DesignBuild build_) {
            this.build_ = JsonField.ofNullable(build_);
            return this;
        }

        /**
         * The {@code commit_sha} property.
         *
         * @param commitSha the value
         * @return this builder
         */
        public Builder commitSha(String commitSha) {
            this.commitSha = commitSha;
            return this;
        }

        /**
         * Where that release runs now.
         *
         * @param places the value
         * @return this builder
         */
        public Builder places(List<DeploymentPlace> places) {
            this.places = Utils.mutableList(places);
            return this;
        }

        /**
         * Adds an item to {@code places}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPlacesItem(DeploymentPlace item) {
            if (this.places == null) {
                this.places = new ArrayList<>();
            }
            this.places.add(item);
            return this;
        }

        /**
         * The {@code release} property.
         *
         * @param release the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder release(ReleaseRef release) {
            this.release = JsonField.ofNullable(release);
            return this;
        }

        /**
         * The Spec version the Screens are read at.
         *
         * @param version the value
         * @return this builder
         */
        public Builder version(Integer version) {
            this.version = version;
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
         * The {@code DesignSource}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DesignSource build() {
            Utils.checkRequired(commitSha, "commit_sha");
            Utils.checkRequired(places, "places");
            Utils.checkRequired(version, "version");
            return new DesignSource(this);
        }
    }

    /**
     * Parse {@code json} as {@code DesignSource}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DesignSource fromJson(String json) {
        return Utils.parse(json, DesignSource.class);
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
