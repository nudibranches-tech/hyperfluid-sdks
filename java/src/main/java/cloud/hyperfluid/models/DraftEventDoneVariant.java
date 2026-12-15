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
 * The end: the assembled Spec (a draft) or the stored Plan (a Plan), the lines dropped and what is
 * still wrong.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DraftEventDoneVariant {
    @JsonProperty("dropped")
    private Integer dropped;

    @JsonProperty("issues")
    private List<String> issues;

    @JsonProperty("plan")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<PlanView> plan = JsonField.missing();

    @JsonProperty("spec")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<DraftSpec> spec = JsonField.missing();

    @JsonProperty("type")
    private String type = "done";

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DraftEventDoneVariant() {}

    private DraftEventDoneVariant(Builder builder) {
        this.dropped = builder.dropped;
        this.issues = Utils.copyList(builder.issues);
        this.plan = builder.plan;
        this.spec = builder.spec;
        this.type = builder.type;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DraftEventDoneVariant}.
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
        builder.dropped = dropped;
        builder.issues = Utils.mutableList(issues);
        builder.plan = plan;
        builder.spec = spec;
        builder.type = type;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code dropped} property.
     *
     * @return the value, never null
     */
    public Integer dropped() {
        return Utils.required(dropped, "dropped");
    }

    /**
     * The {@code issues} property.
     *
     * @return the value, never null
     */
    public List<String> issues() {
        return Utils.required(issues, "issues");
    }

    /**
     * The {@code plan} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<PlanView> plan() {
        return plan.asOptional();
    }

    /**
     * The {@code spec} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<DraftSpec> spec() {
        return spec.asOptional();
    }

    /**
     * The {@code type} property.
     *
     * @return the value, never null
     */
    public String type() {
        return Utils.required(type, "type");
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
        DraftEventDoneVariant that = (DraftEventDoneVariant) o;
        return Objects.equals(dropped, that.dropped)
                && Objects.equals(issues, that.issues)
                && Objects.equals(plan, that.plan)
                && Objects.equals(spec, that.spec)
                && Objects.equals(type, that.type)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(dropped, issues, plan, spec, type, additionalProperties);
    }

    @Override
    public String toString() {
        return "DraftEventDoneVariant{"
                + "dropped="
                + dropped
                + ", issues="
                + issues
                + ", plan="
                + plan
                + ", spec="
                + spec
                + ", type="
                + type
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DraftEventDoneVariant}. */
    public static final class Builder {
        private Integer dropped;
        private List<String> issues;
        private JsonField<PlanView> plan = JsonField.missing();
        private JsonField<DraftSpec> spec = JsonField.missing();
        private String type = "done";
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code dropped} property.
         *
         * @param dropped the value
         * @return this builder
         */
        public Builder dropped(Integer dropped) {
            this.dropped = dropped;
            return this;
        }

        /**
         * The {@code issues} property.
         *
         * @param issues the value
         * @return this builder
         */
        public Builder issues(List<String> issues) {
            this.issues = Utils.mutableList(issues);
            return this;
        }

        /**
         * Adds an item to {@code issues}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addIssuesItem(String item) {
            if (this.issues == null) {
                this.issues = new ArrayList<>();
            }
            this.issues.add(item);
            return this;
        }

        /**
         * The {@code plan} property.
         *
         * @param plan the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder plan(PlanView plan) {
            this.plan = JsonField.ofNullable(plan);
            return this;
        }

        /**
         * The {@code spec} property.
         *
         * @param spec the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder spec(DraftSpec spec) {
            this.spec = JsonField.ofNullable(spec);
            return this;
        }

        /**
         * The {@code type} property.
         *
         * @param type the value
         * @return this builder
         */
        public Builder type(String type) {
            this.type = type;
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
         * The {@code DraftEventDoneVariant}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DraftEventDoneVariant build() {
            Utils.checkRequired(dropped, "dropped");
            Utils.checkRequired(issues, "issues");
            Utils.checkRequired(type, "type");
            return new DraftEventDoneVariant(this);
        }
    }

    /**
     * Parse {@code json} as {@code DraftEventDoneVariant}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DraftEventDoneVariant fromJson(String json) {
        return Utils.parse(json, DraftEventDoneVariant.class);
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
