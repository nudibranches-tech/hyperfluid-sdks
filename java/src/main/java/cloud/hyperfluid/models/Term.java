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
 * A word of the product (<code>v&lt;n&gt;</code>, shown V-n): what it means and how each language
 * says it.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class Term {
    @JsonProperty("entity")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> entity = JsonField.missing();

    @JsonProperty("id")
    private String id;

    @JsonProperty("means")
    private String means;

    @JsonProperty("never")
    private List<String> never;

    @JsonProperty("say")
    private Map<String, String> say;

    @JsonProperty("term")
    private String term;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private Term() {}

    private Term(Builder builder) {
        this.entity = builder.entity;
        this.id = builder.id;
        this.means = builder.means;
        this.never = Utils.copyList(builder.never);
        this.say = Utils.copyMap(builder.say);
        this.term = builder.term;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code Term}.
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
        builder.entity = entity;
        builder.id = id;
        builder.means = means;
        builder.never = Utils.mutableList(never);
        builder.say = Utils.mutableMap(say);
        builder.term = term;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code entity} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> entity() {
        return entity.asOptional();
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
     * The {@code means} property.
     *
     * @return the value, empty when unset
     */
    public Optional<String> means() {
        return Optional.ofNullable(means);
    }

    /**
     * Words never to use for it.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> never() {
        return Optional.ofNullable(never);
    }

    /**
     * The word per language code (<code>en: Batch</code>, <code>fr: Lot</code>).
     *
     * @return the value, empty when unset
     */
    public Optional<Map<String, String>> say() {
        return Optional.ofNullable(say);
    }

    /**
     * The {@code term} property.
     *
     * @return the value, never null
     */
    public String term() {
        return Utils.required(term, "term");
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
        Term that = (Term) o;
        return Objects.equals(entity, that.entity)
                && Objects.equals(id, that.id)
                && Objects.equals(means, that.means)
                && Objects.equals(never, that.never)
                && Objects.equals(say, that.say)
                && Objects.equals(term, that.term)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(entity, id, means, never, say, term, additionalProperties);
    }

    @Override
    public String toString() {
        return "Term{"
                + "entity="
                + entity
                + ", id="
                + id
                + ", means="
                + means
                + ", never="
                + never
                + ", say="
                + say
                + ", term="
                + term
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link Term}. */
    public static final class Builder {
        private JsonField<String> entity = JsonField.missing();
        private String id;
        private String means;
        private List<String> never;
        private Map<String, String> say;
        private String term;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code entity} property.
         *
         * @param entity the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder entity(String entity) {
            this.entity = JsonField.ofNullable(entity);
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
         * The {@code means} property.
         *
         * @param means the value
         * @return this builder
         */
        public Builder means(String means) {
            this.means = means;
            return this;
        }

        /**
         * Words never to use for it.
         *
         * @param never the value
         * @return this builder
         */
        public Builder never(List<String> never) {
            this.never = Utils.mutableList(never);
            return this;
        }

        /**
         * Adds an item to {@code never}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addNeverItem(String item) {
            if (this.never == null) {
                this.never = new ArrayList<>();
            }
            this.never.add(item);
            return this;
        }

        /**
         * The word per language code (<code>en: Batch</code>, <code>fr: Lot</code>).
         *
         * @param say the value
         * @return this builder
         */
        public Builder say(Map<String, String> say) {
            this.say = Utils.mutableMap(say);
            return this;
        }

        /**
         * Puts an entry in {@code say}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putSayItem(String key, String item) {
            if (this.say == null) {
                this.say = new LinkedHashMap<>();
            }
            this.say.put(key, item);
            return this;
        }

        /**
         * The {@code term} property.
         *
         * @param term the value
         * @return this builder
         */
        public Builder term(String term) {
            this.term = term;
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
         * The {@code Term}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public Term build() {
            Utils.checkRequired(id, "id");
            Utils.checkRequired(term, "term");
            return new Term(this);
        }
    }

    /**
     * Parse {@code json} as {@code Term}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static Term fromJson(String json) {
        return Utils.parse(json, Term.class);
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
