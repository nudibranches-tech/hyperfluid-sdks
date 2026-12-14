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
 * One kind of the registry, as a person adding a resource reads it.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ResourceKindView {
    @JsonProperty("attachable")
    private Boolean attachable;

    @JsonProperty("config")
    private List<ConfigKeyView> config;

    @JsonProperty("feature")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> feature = JsonField.missing();

    @JsonProperty("kind")
    private YggResourceKind kind;

    @JsonProperty("offered")
    private Boolean offered;

    @JsonProperty("removal")
    private Removal removal;

    @JsonProperty("summary")
    private String summary;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ResourceKindView() {}

    private ResourceKindView(Builder builder) {
        this.attachable = builder.attachable;
        this.config = Utils.copyList(builder.config);
        this.feature = builder.feature;
        this.kind = builder.kind;
        this.offered = builder.offered;
        this.removal = builder.removal;
        this.summary = builder.summary;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ResourceKindView}.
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
        builder.attachable = attachable;
        builder.config = Utils.mutableList(config);
        builder.feature = feature;
        builder.kind = kind;
        builder.offered = offered;
        builder.removal = removal;
        builder.summary = summary;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * An existing organization resource may be attached instead of having one made.
     *
     * @return the value, never null
     */
    public Boolean attachable() {
        return Utils.required(attachable, "attachable");
    }

    /**
     * The {@code config} property.
     *
     * @return the value, never null
     */
    public List<ConfigKeyView> config() {
        return Utils.required(config, "config");
    }

    /**
     * The organization feature it needs, by its name, when one does.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> feature() {
        return feature.asOptional();
    }

    /**
     * The {@code kind} property.
     *
     * @return the value, never null
     */
    public YggResourceKind kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * The organization has what the kind needs: a resource of it may be added.
     *
     * @return the value, never null
     */
    public Boolean offered() {
        return Utils.required(offered, "offered");
    }

    /**
     * The {@code removal} property.
     *
     * @return the value, never null
     */
    public Removal removal() {
        return Utils.required(removal, "removal");
    }

    /**
     * The {@code summary} property.
     *
     * @return the value, never null
     */
    public String summary() {
        return Utils.required(summary, "summary");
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
        ResourceKindView that = (ResourceKindView) o;
        return Objects.equals(attachable, that.attachable)
                && Objects.equals(config, that.config)
                && Objects.equals(feature, that.feature)
                && Objects.equals(kind, that.kind)
                && Objects.equals(offered, that.offered)
                && Objects.equals(removal, that.removal)
                && Objects.equals(summary, that.summary)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                attachable, config, feature, kind, offered, removal, summary, additionalProperties);
    }

    @Override
    public String toString() {
        return "ResourceKindView{"
                + "attachable="
                + attachable
                + ", config="
                + config
                + ", feature="
                + feature
                + ", kind="
                + kind
                + ", offered="
                + offered
                + ", removal="
                + removal
                + ", summary="
                + summary
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ResourceKindView}. */
    public static final class Builder {
        private Boolean attachable;
        private List<ConfigKeyView> config;
        private JsonField<String> feature = JsonField.missing();
        private YggResourceKind kind;
        private Boolean offered;
        private Removal removal;
        private String summary;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * An existing organization resource may be attached instead of having one made.
         *
         * @param attachable the value
         * @return this builder
         */
        public Builder attachable(Boolean attachable) {
            this.attachable = attachable;
            return this;
        }

        /**
         * The {@code config} property.
         *
         * @param config the value
         * @return this builder
         */
        public Builder config(List<ConfigKeyView> config) {
            this.config = Utils.mutableList(config);
            return this;
        }

        /**
         * Adds an item to {@code config}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addConfigItem(ConfigKeyView item) {
            if (this.config == null) {
                this.config = new ArrayList<>();
            }
            this.config.add(item);
            return this;
        }

        /**
         * The organization feature it needs, by its name, when one does.
         *
         * @param feature the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder feature(String feature) {
            this.feature = JsonField.ofNullable(feature);
            return this;
        }

        /**
         * The {@code kind} property.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(YggResourceKind kind) {
            this.kind = kind;
            return this;
        }

        /**
         * The organization has what the kind needs: a resource of it may be added.
         *
         * @param offered the value
         * @return this builder
         */
        public Builder offered(Boolean offered) {
            this.offered = offered;
            return this;
        }

        /**
         * The {@code removal} property.
         *
         * @param removal the value
         * @return this builder
         */
        public Builder removal(Removal removal) {
            this.removal = removal;
            return this;
        }

        /**
         * The {@code summary} property.
         *
         * @param summary the value
         * @return this builder
         */
        public Builder summary(String summary) {
            this.summary = summary;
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
         * The {@code ResourceKindView}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ResourceKindView build() {
            Utils.checkRequired(attachable, "attachable");
            Utils.checkRequired(config, "config");
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(offered, "offered");
            Utils.checkRequired(removal, "removal");
            Utils.checkRequired(summary, "summary");
            return new ResourceKindView(this);
        }
    }

    /**
     * Parse {@code json} as {@code ResourceKindView}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ResourceKindView fromJson(String json) {
        return Utils.parse(json, ResourceKindView.class);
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
