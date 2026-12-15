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
 * The product-allowed hosts and who may change them.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class BuilderEgressView {
    @JsonProperty("allowed")
    private List<String> allowed;

    @JsonProperty("applied")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> applied = JsonField.missing();

    @JsonProperty("decided_by")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Team> decidedBy = JsonField.missing();

    @JsonProperty("may_allow")
    private Boolean mayAllow;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private BuilderEgressView() {}

    private BuilderEgressView(Builder builder) {
        this.allowed = Utils.copyList(builder.allowed);
        this.applied = builder.applied;
        this.decidedBy = builder.decidedBy;
        this.mayAllow = builder.mayAllow;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code BuilderEgressView}.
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
        builder.allowed = Utils.mutableList(allowed);
        builder.applied = applied;
        builder.decidedBy = decidedBy;
        builder.mayAllow = mayAllow;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The hosts the product's architect allowed for its Builder sessions, oldest first. The
     * template's own hosts (<code>egress</code> in <code>yggdrasil.yaml</code>) come on top of
     * them.
     *
     * @return the value, never null
     */
    public List<String> allowed() {
        return Utils.required(allowed, "allowed");
    }

    /**
     * After a change: how many Builder profiles of the product took it at once (1, or 0 when the
     * product has none yet: its next run writes it).
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> applied() {
        return applied.asOptional();
    }

    /**
     * The {@code decided_by} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Team> decidedBy() {
        return decidedBy.asOptional();
    }

    /**
     * The caller is in the team that decides: they may allow a host.
     *
     * @return the value, never null
     */
    public Boolean mayAllow() {
        return Utils.required(mayAllow, "may_allow");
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
        BuilderEgressView that = (BuilderEgressView) o;
        return Objects.equals(allowed, that.allowed)
                && Objects.equals(applied, that.applied)
                && Objects.equals(decidedBy, that.decidedBy)
                && Objects.equals(mayAllow, that.mayAllow)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(allowed, applied, decidedBy, mayAllow, additionalProperties);
    }

    @Override
    public String toString() {
        return "BuilderEgressView{"
                + "allowed="
                + allowed
                + ", applied="
                + applied
                + ", decidedBy="
                + decidedBy
                + ", mayAllow="
                + mayAllow
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link BuilderEgressView}. */
    public static final class Builder {
        private List<String> allowed;
        private JsonField<Integer> applied = JsonField.missing();
        private JsonField<Team> decidedBy = JsonField.missing();
        private Boolean mayAllow;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The hosts the product's architect allowed for its Builder sessions, oldest first. The
         * template's own hosts (<code>egress</code> in <code>yggdrasil.yaml</code>) come on top of
         * them.
         *
         * @param allowed the value
         * @return this builder
         */
        public Builder allowed(List<String> allowed) {
            this.allowed = Utils.mutableList(allowed);
            return this;
        }

        /**
         * Adds an item to {@code allowed}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addAllowedItem(String item) {
            if (this.allowed == null) {
                this.allowed = new ArrayList<>();
            }
            this.allowed.add(item);
            return this;
        }

        /**
         * After a change: how many Builder profiles of the product took it at once (1, or 0 when
         * the product has none yet: its next run writes it).
         *
         * @param applied the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder applied(Integer applied) {
            this.applied = JsonField.ofNullable(applied);
            return this;
        }

        /**
         * The {@code decided_by} property.
         *
         * @param decidedBy the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder decidedBy(Team decidedBy) {
            this.decidedBy = JsonField.ofNullable(decidedBy);
            return this;
        }

        /**
         * The caller is in the team that decides: they may allow a host.
         *
         * @param mayAllow the value
         * @return this builder
         */
        public Builder mayAllow(Boolean mayAllow) {
            this.mayAllow = mayAllow;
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
         * The {@code BuilderEgressView}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public BuilderEgressView build() {
            Utils.checkRequired(allowed, "allowed");
            Utils.checkRequired(mayAllow, "may_allow");
            return new BuilderEgressView(this);
        }
    }

    /**
     * Parse {@code json} as {@code BuilderEgressView}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static BuilderEgressView fromJson(String json) {
        return Utils.parse(json, BuilderEgressView.class);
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
