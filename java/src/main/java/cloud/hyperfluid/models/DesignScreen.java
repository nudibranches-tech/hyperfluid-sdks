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
 * A Screen of the Spec with everything the Design tab says of it.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DesignScreen {
    @JsonProperty("components")
    private List<DesignComponent> components;

    @JsonProperty("failed")
    private Integer failed;

    @JsonProperty("feature")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> feature = JsonField.missing();

    @JsonProperty("findings")
    private Integer findings;

    @JsonProperty("id")
    private String id;

    @JsonProperty("journeys")
    private List<JourneyStepRef> journeys;

    @JsonProperty("key")
    private String key;

    @JsonProperty("look")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> look = JsonField.missing();

    @JsonProperty("path")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> path = JsonField.missing();

    @JsonProperty("purpose")
    private String purpose;

    @JsonProperty("roles")
    private List<String> roles;

    @JsonProperty("serves")
    private List<String> serves;

    @JsonProperty("states")
    private List<DesignState> states;

    @JsonProperty("title")
    private String title;

    @JsonProperty("widths")
    private List<Integer> widths;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DesignScreen() {}

    private DesignScreen(Builder builder) {
        this.components = Utils.copyList(builder.components);
        this.failed = builder.failed;
        this.feature = builder.feature;
        this.findings = builder.findings;
        this.id = builder.id;
        this.journeys = Utils.copyList(builder.journeys);
        this.key = builder.key;
        this.look = builder.look;
        this.path = builder.path;
        this.purpose = builder.purpose;
        this.roles = Utils.copyList(builder.roles);
        this.serves = Utils.copyList(builder.serves);
        this.states = Utils.copyList(builder.states);
        this.title = builder.title;
        this.widths = Utils.copyList(builder.widths);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DesignScreen}.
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
        builder.components = Utils.mutableList(components);
        builder.failed = failed;
        builder.feature = feature;
        builder.findings = findings;
        builder.id = id;
        builder.journeys = Utils.mutableList(journeys);
        builder.key = key;
        builder.look = look;
        builder.path = path;
        builder.purpose = purpose;
        builder.roles = Utils.mutableList(roles);
        builder.serves = Utils.mutableList(serves);
        builder.states = Utils.mutableList(states);
        builder.title = title;
        builder.widths = Utils.mutableList(widths);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code components} property.
     *
     * @return the value, never null
     */
    public List<DesignComponent> components() {
        return Utils.required(components, "components");
    }

    /**
     * Renders that failed.
     *
     * @return the value, never null
     */
    public Integer failed() {
        return Utils.required(failed, "failed");
    }

    /**
     * The feature it belongs to (the folder of <code>specs/</code>).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> feature() {
        return feature.asOptional();
    }

    /**
     * Findings over every state and width.
     *
     * @return the value, never null
     */
    public Integer findings() {
        return Utils.required(findings, "findings");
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
     * The {@code journeys} property.
     *
     * @return the value, never null
     */
    public List<JourneyStepRef> journeys() {
        return Utils.required(journeys, "journeys");
    }

    /**
     * The item key (<code>&lt;product&gt;/screen/s1</code>).
     *
     * @return the value, never null
     */
    public String key() {
        return Utils.required(key, "key");
    }

    /**
     * The {@code look} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> look() {
        return look.asOptional();
    }

    /**
     * The {@code path} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> path() {
        return path.asOptional();
    }

    /**
     * The {@code purpose} property.
     *
     * @return the value, never null
     */
    public String purpose() {
        return Utils.required(purpose, "purpose");
    }

    /**
     * Role ids.
     *
     * @return the value, never null
     */
    public List<String> roles() {
        return Utils.required(roles, "roles");
    }

    /**
     * Need, Example, Access and Rule ids.
     *
     * @return the value, never null
     */
    public List<String> serves() {
        return Utils.required(serves, "serves");
    }

    /**
     * The {@code states} property.
     *
     * @return the value, never null
     */
    public List<DesignState> states() {
        return Utils.required(states, "states");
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
     * The {@code widths} property.
     *
     * @return the value, never null
     */
    public List<Integer> widths() {
        return Utils.required(widths, "widths");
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
        DesignScreen that = (DesignScreen) o;
        return Objects.equals(components, that.components)
                && Objects.equals(failed, that.failed)
                && Objects.equals(feature, that.feature)
                && Objects.equals(findings, that.findings)
                && Objects.equals(id, that.id)
                && Objects.equals(journeys, that.journeys)
                && Objects.equals(key, that.key)
                && Objects.equals(look, that.look)
                && Objects.equals(path, that.path)
                && Objects.equals(purpose, that.purpose)
                && Objects.equals(roles, that.roles)
                && Objects.equals(serves, that.serves)
                && Objects.equals(states, that.states)
                && Objects.equals(title, that.title)
                && Objects.equals(widths, that.widths)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                components,
                failed,
                feature,
                findings,
                id,
                journeys,
                key,
                look,
                path,
                purpose,
                roles,
                serves,
                states,
                title,
                widths,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "DesignScreen{"
                + "components="
                + components
                + ", failed="
                + failed
                + ", feature="
                + feature
                + ", findings="
                + findings
                + ", id="
                + id
                + ", journeys="
                + journeys
                + ", key="
                + key
                + ", look="
                + look
                + ", path="
                + path
                + ", purpose="
                + purpose
                + ", roles="
                + roles
                + ", serves="
                + serves
                + ", states="
                + states
                + ", title="
                + title
                + ", widths="
                + widths
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DesignScreen}. */
    public static final class Builder {
        private List<DesignComponent> components;
        private Integer failed;
        private JsonField<String> feature = JsonField.missing();
        private Integer findings;
        private String id;
        private List<JourneyStepRef> journeys;
        private String key;
        private JsonField<String> look = JsonField.missing();
        private JsonField<String> path = JsonField.missing();
        private String purpose;
        private List<String> roles;
        private List<String> serves;
        private List<DesignState> states;
        private String title;
        private List<Integer> widths;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code components} property.
         *
         * @param components the value
         * @return this builder
         */
        public Builder components(List<DesignComponent> components) {
            this.components = Utils.mutableList(components);
            return this;
        }

        /**
         * Adds an item to {@code components}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addComponentsItem(DesignComponent item) {
            if (this.components == null) {
                this.components = new ArrayList<>();
            }
            this.components.add(item);
            return this;
        }

        /**
         * Renders that failed.
         *
         * @param failed the value
         * @return this builder
         */
        public Builder failed(Integer failed) {
            this.failed = failed;
            return this;
        }

        /**
         * The feature it belongs to (the folder of <code>specs/</code>).
         *
         * @param feature the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder feature(String feature) {
            this.feature = JsonField.ofNullable(feature);
            return this;
        }

        /**
         * Findings over every state and width.
         *
         * @param findings the value
         * @return this builder
         */
        public Builder findings(Integer findings) {
            this.findings = findings;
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
         * The {@code journeys} property.
         *
         * @param journeys the value
         * @return this builder
         */
        public Builder journeys(List<JourneyStepRef> journeys) {
            this.journeys = Utils.mutableList(journeys);
            return this;
        }

        /**
         * Adds an item to {@code journeys}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addJourneysItem(JourneyStepRef item) {
            if (this.journeys == null) {
                this.journeys = new ArrayList<>();
            }
            this.journeys.add(item);
            return this;
        }

        /**
         * The item key (<code>&lt;product&gt;/screen/s1</code>).
         *
         * @param key the value
         * @return this builder
         */
        public Builder key(String key) {
            this.key = key;
            return this;
        }

        /**
         * The {@code look} property.
         *
         * @param look the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder look(String look) {
            this.look = JsonField.ofNullable(look);
            return this;
        }

        /**
         * The {@code path} property.
         *
         * @param path the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder path(String path) {
            this.path = JsonField.ofNullable(path);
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
         * Role ids.
         *
         * @param roles the value
         * @return this builder
         */
        public Builder roles(List<String> roles) {
            this.roles = Utils.mutableList(roles);
            return this;
        }

        /**
         * Adds an item to {@code roles}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addRolesItem(String item) {
            if (this.roles == null) {
                this.roles = new ArrayList<>();
            }
            this.roles.add(item);
            return this;
        }

        /**
         * Need, Example, Access and Rule ids.
         *
         * @param serves the value
         * @return this builder
         */
        public Builder serves(List<String> serves) {
            this.serves = Utils.mutableList(serves);
            return this;
        }

        /**
         * Adds an item to {@code serves}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addServesItem(String item) {
            if (this.serves == null) {
                this.serves = new ArrayList<>();
            }
            this.serves.add(item);
            return this;
        }

        /**
         * The {@code states} property.
         *
         * @param states the value
         * @return this builder
         */
        public Builder states(List<DesignState> states) {
            this.states = Utils.mutableList(states);
            return this;
        }

        /**
         * Adds an item to {@code states}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addStatesItem(DesignState item) {
            if (this.states == null) {
                this.states = new ArrayList<>();
            }
            this.states.add(item);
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
         * The {@code widths} property.
         *
         * @param widths the value
         * @return this builder
         */
        public Builder widths(List<Integer> widths) {
            this.widths = Utils.mutableList(widths);
            return this;
        }

        /**
         * Adds an item to {@code widths}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addWidthsItem(Integer item) {
            if (this.widths == null) {
                this.widths = new ArrayList<>();
            }
            this.widths.add(item);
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
         * The {@code DesignScreen}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DesignScreen build() {
            Utils.checkRequired(components, "components");
            Utils.checkRequired(failed, "failed");
            Utils.checkRequired(findings, "findings");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(journeys, "journeys");
            Utils.checkRequired(key, "key");
            Utils.checkRequired(purpose, "purpose");
            Utils.checkRequired(roles, "roles");
            Utils.checkRequired(serves, "serves");
            Utils.checkRequired(states, "states");
            Utils.checkRequired(title, "title");
            Utils.checkRequired(widths, "widths");
            return new DesignScreen(this);
        }
    }

    /**
     * Parse {@code json} as {@code DesignScreen}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DesignScreen fromJson(String json) {
        return Utils.parse(json, DesignScreen.class);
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
