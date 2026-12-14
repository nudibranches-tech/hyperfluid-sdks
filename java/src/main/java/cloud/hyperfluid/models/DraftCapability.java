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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A capability of a drafted Spec: a feature document.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DraftCapability {
    @JsonProperty("access")
    private List<AccessEntry> access;

    @JsonProperty("entities")
    private List<Entity> entities;

    @JsonProperty("example_titles")
    private Map<String, String> exampleTitles;

    @JsonProperty("examples")
    private List<Example> examples;

    @JsonProperty("hooks")
    private List<Hook> hooks;

    @JsonProperty("needs")
    private List<Need> needs;

    @JsonProperty("purpose")
    private String purpose;

    @JsonProperty("rules")
    private List<YggRule> rules;

    @JsonProperty("screens")
    private List<Screen> screens;

    @JsonProperty("slug")
    private String slug;

    @JsonProperty("state_machines")
    private List<StateMachine> stateMachines;

    @JsonProperty("title")
    private String title;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DraftCapability() {}

    private DraftCapability(Builder builder) {
        this.access = Utils.copyList(builder.access);
        this.entities = Utils.copyList(builder.entities);
        this.exampleTitles = Utils.copyMap(builder.exampleTitles);
        this.examples = Utils.copyList(builder.examples);
        this.hooks = Utils.copyList(builder.hooks);
        this.needs = Utils.copyList(builder.needs);
        this.purpose = builder.purpose;
        this.rules = Utils.copyList(builder.rules);
        this.screens = Utils.copyList(builder.screens);
        this.slug = builder.slug;
        this.stateMachines = Utils.copyList(builder.stateMachines);
        this.title = builder.title;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DraftCapability}.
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
        builder.access = Utils.mutableList(access);
        builder.entities = Utils.mutableList(entities);
        builder.exampleTitles = Utils.mutableMap(exampleTitles);
        builder.examples = Utils.mutableList(examples);
        builder.hooks = Utils.mutableList(hooks);
        builder.needs = Utils.mutableList(needs);
        builder.purpose = purpose;
        builder.rules = Utils.mutableList(rules);
        builder.screens = Utils.mutableList(screens);
        builder.slug = slug;
        builder.stateMachines = Utils.mutableList(stateMachines);
        builder.title = title;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code access} property.
     *
     * @return the value, empty when unset
     */
    public Optional<List<AccessEntry>> access() {
        return Optional.ofNullable(access);
    }

    /**
     * The data the capability keeps: its entities with their fields.
     *
     * @return the value, empty when unset
     */
    public Optional<List<Entity>> entities() {
        return Optional.ofNullable(entities);
    }

    /**
     * Example titles, by example id.
     *
     * @return the value, empty when unset
     */
    public Optional<Map<String, String>> exampleTitles() {
        return Optional.ofNullable(exampleTitles);
    }

    /**
     * The {@code examples} property.
     *
     * @return the value, empty when unset
     */
    public Optional<List<Example>> examples() {
        return Optional.ofNullable(examples);
    }

    /**
     * Where the code enforces its rules.
     *
     * @return the value, empty when unset
     */
    public Optional<List<Hook>> hooks() {
        return Optional.ofNullable(hooks);
    }

    /**
     * The {@code needs} property.
     *
     * @return the value, empty when unset
     */
    public Optional<List<Need>> needs() {
        return Optional.ofNullable(needs);
    }

    /**
     * The {@code purpose} property.
     *
     * @return the value, empty when unset
     */
    public Optional<String> purpose() {
        return Optional.ofNullable(purpose);
    }

    /**
     * The {@code rules} property.
     *
     * @return the value, empty when unset
     */
    public Optional<List<YggRule>> rules() {
        return Optional.ofNullable(rules);
    }

    /**
     * The pages of the feature, with their states (ADR-0060 D14).
     *
     * @return the value, empty when unset
     */
    public Optional<List<Screen>> screens() {
        return Optional.ofNullable(screens);
    }

    /**
     * The {@code slug} property.
     *
     * @return the value, never null
     */
    public String slug() {
        return Utils.required(slug, "slug");
    }

    /**
     * The states the records of its entities go through, at most one per entity.
     *
     * @return the value, empty when unset
     */
    public Optional<List<StateMachine>> stateMachines() {
        return Optional.ofNullable(stateMachines);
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
        DraftCapability that = (DraftCapability) o;
        return Objects.equals(access, that.access)
                && Objects.equals(entities, that.entities)
                && Objects.equals(exampleTitles, that.exampleTitles)
                && Objects.equals(examples, that.examples)
                && Objects.equals(hooks, that.hooks)
                && Objects.equals(needs, that.needs)
                && Objects.equals(purpose, that.purpose)
                && Objects.equals(rules, that.rules)
                && Objects.equals(screens, that.screens)
                && Objects.equals(slug, that.slug)
                && Objects.equals(stateMachines, that.stateMachines)
                && Objects.equals(title, that.title)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                access,
                entities,
                exampleTitles,
                examples,
                hooks,
                needs,
                purpose,
                rules,
                screens,
                slug,
                stateMachines,
                title,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "DraftCapability{"
                + "access="
                + access
                + ", entities="
                + entities
                + ", exampleTitles="
                + exampleTitles
                + ", examples="
                + examples
                + ", hooks="
                + hooks
                + ", needs="
                + needs
                + ", purpose="
                + purpose
                + ", rules="
                + rules
                + ", screens="
                + screens
                + ", slug="
                + slug
                + ", stateMachines="
                + stateMachines
                + ", title="
                + title
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DraftCapability}. */
    public static final class Builder {
        private List<AccessEntry> access;
        private List<Entity> entities;
        private Map<String, String> exampleTitles;
        private List<Example> examples;
        private List<Hook> hooks;
        private List<Need> needs;
        private String purpose;
        private List<YggRule> rules;
        private List<Screen> screens;
        private String slug;
        private List<StateMachine> stateMachines;
        private String title;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code access} property.
         *
         * @param access the value
         * @return this builder
         */
        public Builder access(List<AccessEntry> access) {
            this.access = Utils.mutableList(access);
            return this;
        }

        /**
         * Adds an item to {@code access}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addAccessItem(AccessEntry item) {
            if (this.access == null) {
                this.access = new ArrayList<>();
            }
            this.access.add(item);
            return this;
        }

        /**
         * The data the capability keeps: its entities with their fields.
         *
         * @param entities the value
         * @return this builder
         */
        public Builder entities(List<Entity> entities) {
            this.entities = Utils.mutableList(entities);
            return this;
        }

        /**
         * Adds an item to {@code entities}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addEntitiesItem(Entity item) {
            if (this.entities == null) {
                this.entities = new ArrayList<>();
            }
            this.entities.add(item);
            return this;
        }

        /**
         * Example titles, by example id.
         *
         * @param exampleTitles the value
         * @return this builder
         */
        public Builder exampleTitles(Map<String, String> exampleTitles) {
            this.exampleTitles = Utils.mutableMap(exampleTitles);
            return this;
        }

        /**
         * Puts an entry in {@code example_titles}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putExampleTitlesItem(String key, String item) {
            if (this.exampleTitles == null) {
                this.exampleTitles = new LinkedHashMap<>();
            }
            this.exampleTitles.put(key, item);
            return this;
        }

        /**
         * The {@code examples} property.
         *
         * @param examples the value
         * @return this builder
         */
        public Builder examples(List<Example> examples) {
            this.examples = Utils.mutableList(examples);
            return this;
        }

        /**
         * Adds an item to {@code examples}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addExamplesItem(Example item) {
            if (this.examples == null) {
                this.examples = new ArrayList<>();
            }
            this.examples.add(item);
            return this;
        }

        /**
         * Where the code enforces its rules.
         *
         * @param hooks the value
         * @return this builder
         */
        public Builder hooks(List<Hook> hooks) {
            this.hooks = Utils.mutableList(hooks);
            return this;
        }

        /**
         * Adds an item to {@code hooks}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addHooksItem(Hook item) {
            if (this.hooks == null) {
                this.hooks = new ArrayList<>();
            }
            this.hooks.add(item);
            return this;
        }

        /**
         * The {@code needs} property.
         *
         * @param needs the value
         * @return this builder
         */
        public Builder needs(List<Need> needs) {
            this.needs = Utils.mutableList(needs);
            return this;
        }

        /**
         * Adds an item to {@code needs}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addNeedsItem(Need item) {
            if (this.needs == null) {
                this.needs = new ArrayList<>();
            }
            this.needs.add(item);
            return this;
        }

        /**
         * The {@code purpose} property.
         *
         * @param purpose the value
         * @return this builder
         */
        public Builder purpose(String purpose) {
            this.purpose = purpose;
            return this;
        }

        /**
         * The {@code rules} property.
         *
         * @param rules the value
         * @return this builder
         */
        public Builder rules(List<YggRule> rules) {
            this.rules = Utils.mutableList(rules);
            return this;
        }

        /**
         * Adds an item to {@code rules}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addRulesItem(YggRule item) {
            if (this.rules == null) {
                this.rules = new ArrayList<>();
            }
            this.rules.add(item);
            return this;
        }

        /**
         * The pages of the feature, with their states (ADR-0060 D14).
         *
         * @param screens the value
         * @return this builder
         */
        public Builder screens(List<Screen> screens) {
            this.screens = Utils.mutableList(screens);
            return this;
        }

        /**
         * Adds an item to {@code screens}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addScreensItem(Screen item) {
            if (this.screens == null) {
                this.screens = new ArrayList<>();
            }
            this.screens.add(item);
            return this;
        }

        /**
         * The {@code slug} property.
         *
         * @param slug the value
         * @return this builder
         */
        public Builder slug(String slug) {
            this.slug = slug;
            return this;
        }

        /**
         * The states the records of its entities go through, at most one per entity.
         *
         * @param stateMachines the value
         * @return this builder
         */
        public Builder stateMachines(List<StateMachine> stateMachines) {
            this.stateMachines = Utils.mutableList(stateMachines);
            return this;
        }

        /**
         * Adds an item to {@code state_machines}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addStateMachinesItem(StateMachine item) {
            if (this.stateMachines == null) {
                this.stateMachines = new ArrayList<>();
            }
            this.stateMachines.add(item);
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
         * The {@code DraftCapability}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DraftCapability build() {
            Utils.checkRequired(slug, "slug");
            Utils.checkRequired(title, "title");
            return new DraftCapability(this);
        }
    }

    /**
     * Parse {@code json} as {@code DraftCapability}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DraftCapability fromJson(String json) {
        return Utils.parse(json, DraftCapability.class);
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
