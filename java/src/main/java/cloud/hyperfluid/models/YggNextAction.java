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
 * The one thing a Change waits for now. <code>YggNextAction</code> in the API: the log
 * investigation agent has a <code>NextAction</code> of its own.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class YggNextAction {
    @JsonProperty("blocked_by")
    private List<Blocker> blockedBy;

    @JsonProperty("step")
    private NextStep step;

    @JsonProperty("who")
    private List<Assignee> who;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private YggNextAction() {}

    private YggNextAction(Builder builder) {
        this.blockedBy = Utils.copyList(builder.blockedBy);
        this.step = builder.step;
        this.who = Utils.copyList(builder.who);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code YggNextAction}.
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
        builder.blockedBy = Utils.mutableList(blockedBy);
        builder.step = step;
        builder.who = Utils.mutableList(who);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code blocked_by} property.
     *
     * @return the value, empty when unset
     */
    public Optional<List<Blocker>> blockedBy() {
        return Optional.ofNullable(blockedBy);
    }

    /**
     * The {@code step} property.
     *
     * @return the value, never null
     */
    public NextStep step() {
        return Utils.required(step, "step");
    }

    /**
     * Who must act; empty while the platform works (a Build, a Preview deploying).
     *
     * @return the value, never null
     */
    public List<Assignee> who() {
        return Utils.required(who, "who");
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
        YggNextAction that = (YggNextAction) o;
        return Objects.equals(blockedBy, that.blockedBy)
                && Objects.equals(step, that.step)
                && Objects.equals(who, that.who)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(blockedBy, step, who, additionalProperties);
    }

    @Override
    public String toString() {
        return "YggNextAction{"
                + "blockedBy="
                + blockedBy
                + ", step="
                + step
                + ", who="
                + who
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link YggNextAction}. */
    public static final class Builder {
        private List<Blocker> blockedBy;
        private NextStep step;
        private List<Assignee> who;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code blocked_by} property.
         *
         * @param blockedBy the value
         * @return this builder
         */
        public Builder blockedBy(List<Blocker> blockedBy) {
            this.blockedBy = Utils.mutableList(blockedBy);
            return this;
        }

        /**
         * Adds an item to {@code blocked_by}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addBlockedByItem(Blocker item) {
            if (this.blockedBy == null) {
                this.blockedBy = new ArrayList<>();
            }
            this.blockedBy.add(item);
            return this;
        }

        /**
         * The {@code step} property.
         *
         * @param step the value
         * @return this builder
         */
        public Builder step(NextStep step) {
            this.step = step;
            return this;
        }

        /**
         * Who must act; empty while the platform works (a Build, a Preview deploying).
         *
         * @param who the value
         * @return this builder
         */
        public Builder who(List<Assignee> who) {
            this.who = Utils.mutableList(who);
            return this;
        }

        /**
         * Adds an item to {@code who}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addWhoItem(Assignee item) {
            if (this.who == null) {
                this.who = new ArrayList<>();
            }
            this.who.add(item);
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
         * The {@code YggNextAction}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public YggNextAction build() {
            Utils.checkRequired(step, "step");
            Utils.checkRequired(who, "who");
            return new YggNextAction(this);
        }
    }

    /**
     * Parse {@code json} as {@code YggNextAction}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static YggNextAction fromJson(String json) {
        return Utils.parse(json, YggNextAction.class);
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
