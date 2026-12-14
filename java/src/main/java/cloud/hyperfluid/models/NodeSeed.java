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
 * What a new product starts from (ADR-0060 D13.2, the v4 journey's New product).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class NodeSeed {
    @JsonProperty("next_versions")
    private List<NextVersion> nextVersions;

    @JsonProperty("release_mode")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ReleaseMode> releaseMode = JsonField.missing();

    @JsonProperty("spec")
    private DraftSpec spec;

    @JsonProperty("template")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> template = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private NodeSeed() {}

    private NodeSeed(Builder builder) {
        this.nextVersions = Utils.copyList(builder.nextVersions);
        this.releaseMode = builder.releaseMode;
        this.spec = builder.spec;
        this.template = builder.template;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code NodeSeed}.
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
        builder.nextVersions = Utils.mutableList(nextVersions);
        builder.releaseMode = releaseMode;
        builder.spec = spec;
        builder.template = template;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The later versions the person chose not to build yet ("Choose a first version"): kept with
     * the product, out of its Spec, until they ask for them. <code>spec.versions</code> holds the
     * version built now, whose needs become the product's resources.
     *
     * @return the value, empty when unset
     */
    public Optional<List<NextVersion>> nextVersions() {
        return Optional.ofNullable(nextVersions);
    }

    /**
     * The {@code release_mode} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ReleaseMode> releaseMode() {
        return releaseMode.asOptional();
    }

    /**
     * The {@code spec} property.
     *
     * @return the value, never null
     */
    public DraftSpec spec() {
        return Utils.required(spec, "spec");
    }

    /**
     * The reference design: <code>internal-web-app-python-v3</code>, the only one offered, and the
     * default when absent; any other is refused.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> template() {
        return template.asOptional();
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
        NodeSeed that = (NodeSeed) o;
        return Objects.equals(nextVersions, that.nextVersions)
                && Objects.equals(releaseMode, that.releaseMode)
                && Objects.equals(spec, that.spec)
                && Objects.equals(template, that.template)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nextVersions, releaseMode, spec, template, additionalProperties);
    }

    @Override
    public String toString() {
        return "NodeSeed{"
                + "nextVersions="
                + nextVersions
                + ", releaseMode="
                + releaseMode
                + ", spec="
                + spec
                + ", template="
                + template
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link NodeSeed}. */
    public static final class Builder {
        private List<NextVersion> nextVersions;
        private JsonField<ReleaseMode> releaseMode = JsonField.missing();
        private DraftSpec spec;
        private JsonField<String> template = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The later versions the person chose not to build yet ("Choose a first version"): kept
         * with the product, out of its Spec, until they ask for them. <code>spec.versions</code>
         * holds the version built now, whose needs become the product's resources.
         *
         * @param nextVersions the value
         * @return this builder
         */
        public Builder nextVersions(List<NextVersion> nextVersions) {
            this.nextVersions = Utils.mutableList(nextVersions);
            return this;
        }

        /**
         * Adds an item to {@code next_versions}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addNextVersionsItem(NextVersion item) {
            if (this.nextVersions == null) {
                this.nextVersions = new ArrayList<>();
            }
            this.nextVersions.add(item);
            return this;
        }

        /**
         * The {@code release_mode} property.
         *
         * @param releaseMode the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder releaseMode(ReleaseMode releaseMode) {
            this.releaseMode = JsonField.ofNullable(releaseMode);
            return this;
        }

        /**
         * The {@code spec} property.
         *
         * @param spec the value
         * @return this builder
         */
        public Builder spec(DraftSpec spec) {
            this.spec = spec;
            return this;
        }

        /**
         * The reference design: <code>internal-web-app-python-v3</code>, the only one offered, and
         * the default when absent; any other is refused.
         *
         * @param template the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder template(String template) {
            this.template = JsonField.ofNullable(template);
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
         * The {@code NodeSeed}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public NodeSeed build() {
            Utils.checkRequired(spec, "spec");
            return new NodeSeed(this);
        }
    }

    /**
     * Parse {@code json} as {@code NodeSeed}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static NodeSeed fromJson(String json) {
        return Utils.parse(json, NodeSeed.class);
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
