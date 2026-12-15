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

/**
 * A piece of infrastructure a part needs, in the platform's own kinds.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class Resource {
    @JsonProperty("config")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Map<String, Object>> config = JsonField.missing();

    @JsonProperty("existing")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> existing = JsonField.missing();

    @JsonProperty("id")
    private String id;

    @JsonProperty("kind")
    private YggResourceKind kind;

    @JsonProperty("name")
    private String name;

    @JsonProperty("part")
    private String part;

    @JsonProperty("previews")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<PreviewsChoice> previews = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private Resource() {}

    private Resource(Builder builder) {
        this.config = builder.config.map(Utils::copyMap);
        this.existing = builder.existing;
        this.id = builder.id;
        this.kind = builder.kind;
        this.name = builder.name;
        this.part = builder.part;
        this.previews = builder.previews;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code Resource}.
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
        builder.config = config.map(Utils::mutableMap);
        builder.existing = existing;
        builder.id = id;
        builder.kind = kind;
        builder.name = name;
        builder.part = part;
        builder.previews = previews;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code config} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Map<String, Object>> config() {
        return config.asOptional();
    }

    /**
     * The organization's existing resource (name or id) this one attaches instead of having one
     * made: never deleted by Yggdrasil, only detached (<code>postgres</code>, <code>bucket</code>).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> existing() {
        return existing.asOptional();
    }

    /**
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public String id() {
        return Utils.required(id, "id");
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
     * The {@code name} property.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * The slug of the part that owns it.
     *
     * @return the value, never null
     */
    public String part() {
        return Utils.required(part, "part");
    }

    /**
     * The {@code previews} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<PreviewsChoice> previews() {
        return previews.asOptional();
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
        Resource that = (Resource) o;
        return Objects.equals(config, that.config)
                && Objects.equals(existing, that.existing)
                && Objects.equals(id, that.id)
                && Objects.equals(kind, that.kind)
                && Objects.equals(name, that.name)
                && Objects.equals(part, that.part)
                && Objects.equals(previews, that.previews)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(config, existing, id, kind, name, part, previews, additionalProperties);
    }

    @Override
    public String toString() {
        return "Resource{"
                + "config="
                + config
                + ", existing="
                + existing
                + ", id="
                + id
                + ", kind="
                + kind
                + ", name="
                + name
                + ", part="
                + part
                + ", previews="
                + previews
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link Resource}. */
    public static final class Builder {
        private JsonField<Map<String, Object>> config = JsonField.missing();
        private JsonField<String> existing = JsonField.missing();
        private String id;
        private YggResourceKind kind;
        private String name;
        private String part;
        private JsonField<PreviewsChoice> previews = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code config} property.
         *
         * @param config the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder config(Map<String, Object> config) {
            this.config = JsonField.ofNullable(Utils.mutableMap(config));
            return this;
        }

        /**
         * Puts an entry in {@code config}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putConfigItem(String key, Object item) {
            Map<String, Object> items = this.config.orNull();
            if (items == null) {
                items = new LinkedHashMap<>();
                this.config = JsonField.ofNullable(items);
            }
            items.put(key, item);
            return this;
        }

        /**
         * The organization's existing resource (name or id) this one attaches instead of having one
         * made: never deleted by Yggdrasil, only detached (<code>postgres</code>, <code>bucket
         * </code>).
         *
         * @param existing the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder existing(String existing) {
            this.existing = JsonField.ofNullable(existing);
            return this;
        }

        /**
         * The {@code id} property.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(String id) {
            this.id = id;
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
         * The {@code name} property.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * The slug of the part that owns it.
         *
         * @param part the value
         * @return this builder
         */
        public Builder part(String part) {
            this.part = part;
            return this;
        }

        /**
         * The {@code previews} property.
         *
         * @param previews the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder previews(PreviewsChoice previews) {
            this.previews = JsonField.ofNullable(previews);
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
         * The {@code Resource}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public Resource build() {
            Utils.checkRequired(id, "id");
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(part, "part");
            return new Resource(this);
        }
    }

    /**
     * Parse {@code json} as {@code Resource}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static Resource fromJson(String json) {
        return Utils.parse(json, Resource.class);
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
