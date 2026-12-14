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
 * A Spec item a test of the Build proves, as the Spec at the built commit states it.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class TestedItem {
    @JsonProperty("capability")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> capability = JsonField.missing();

    @JsonProperty("example")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Example> example = JsonField.missing();

    @JsonProperty("id")
    private String id;

    @JsonProperty("key")
    private String key;

    @JsonProperty("kind")
    private ItemKind kind;

    @JsonProperty("rule")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> rule = JsonField.missing();

    @JsonProperty("title")
    private String title;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private TestedItem() {}

    private TestedItem(Builder builder) {
        this.capability = builder.capability;
        this.example = builder.example;
        this.id = builder.id;
        this.key = builder.key;
        this.kind = builder.kind;
        this.rule = builder.rule;
        this.title = builder.title;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code TestedItem}.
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
        builder.capability = capability;
        builder.example = example;
        builder.id = id;
        builder.key = key;
        builder.kind = kind;
        builder.rule = rule;
        builder.title = title;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The feature it is written in, as the Spec page names it (<code>?capability=</code>).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> capability() {
        return capability.asOptional();
    }

    /**
     * The {@code example} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Example> example() {
        return example.asOptional();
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
     * <code>&lt;node&gt;/&lt;kind&gt;/&lt;id&gt;</code>, as <code>BuildTest.item_keys</code> names
     * it.
     *
     * @return the value, never null
     */
    public String key() {
        return Utils.required(key, "key");
    }

    /**
     * The {@code kind} property.
     *
     * @return the value, never null
     */
    public ItemKind kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * The Rule's text, when the item is a Rule.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> rule() {
        return rule.asOptional();
    }

    /**
     * The {@code title} property.
     *
     * @return the value, never null
     */
    public String title() {
        return Utils.required(title, "title");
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
        TestedItem that = (TestedItem) o;
        return Objects.equals(capability, that.capability)
                && Objects.equals(example, that.example)
                && Objects.equals(id, that.id)
                && Objects.equals(key, that.key)
                && Objects.equals(kind, that.kind)
                && Objects.equals(rule, that.rule)
                && Objects.equals(title, that.title)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(capability, example, id, key, kind, rule, title, additionalProperties);
    }

    @Override
    public String toString() {
        return "TestedItem{"
                + "capability="
                + capability
                + ", example="
                + example
                + ", id="
                + id
                + ", key="
                + key
                + ", kind="
                + kind
                + ", rule="
                + rule
                + ", title="
                + title
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link TestedItem}. */
    public static final class Builder {
        private JsonField<String> capability = JsonField.missing();
        private JsonField<Example> example = JsonField.missing();
        private String id;
        private String key;
        private ItemKind kind;
        private JsonField<String> rule = JsonField.missing();
        private String title;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The feature it is written in, as the Spec page names it (<code>?capability=</code>).
         *
         * @param capability the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder capability(String capability) {
            this.capability = JsonField.ofNullable(capability);
            return this;
        }

        /**
         * The {@code example} property.
         *
         * @param example the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder example(Example example) {
            this.example = JsonField.ofNullable(example);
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
         * <code>&lt;node&gt;/&lt;kind&gt;/&lt;id&gt;</code>, as <code>BuildTest.item_keys</code>
         * names it.
         *
         * @param key the value
         * @return this builder
         */
        public Builder key(String key) {
            this.key = key;
            return this;
        }

        /**
         * The {@code kind} property.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(ItemKind kind) {
            this.kind = kind;
            return this;
        }

        /**
         * The Rule's text, when the item is a Rule.
         *
         * @param rule the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder rule(String rule) {
            this.rule = JsonField.ofNullable(rule);
            return this;
        }

        /**
         * The {@code title} property.
         *
         * @param title the value
         * @return this builder
         */
        public Builder title(String title) {
            this.title = title;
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
         * The {@code TestedItem}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public TestedItem build() {
            Utils.checkRequired(id, "id");
            Utils.checkRequired(key, "key");
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(title, "title");
            return new TestedItem(this);
        }
    }

    /**
     * Parse {@code json} as {@code TestedItem}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static TestedItem fromJson(String json) {
        return Utils.parse(json, TestedItem.class);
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
