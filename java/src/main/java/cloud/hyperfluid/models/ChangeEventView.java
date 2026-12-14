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

import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * One step in the activity of a Change. <code>kind</code> is the event's word (<code>created</code>
 * , <code>edited</code>, <code>run_finished</code>, <code>built</code>, <code>submitted</code>,
 * <code>approved</code>, <code>apply_queued</code>, <code>applied</code>, <code>released</code>,
 * <code>pinned</code>, <code>signed_off</code>, <code>shipped</code>, <code>closed</code>…); the
 * console puts it into words with <code>data</code>.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ChangeEventView {
    @JsonProperty("actor_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> actorId = JsonField.missing();

    @JsonProperty("actor_kind")
    private String actorKind;

    @JsonProperty("agent")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<EventAgent> agent = JsonField.missing();

    @JsonProperty("at")
    private OffsetDateTime at;

    @JsonProperty("data")
    private Map<String, Object> data;

    @JsonProperty("kind")
    private String kind;

    @JsonProperty("on_behalf_of")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> onBehalfOf = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ChangeEventView() {}

    private ChangeEventView(Builder builder) {
        this.actorId = builder.actorId;
        this.actorKind = builder.actorKind;
        this.agent = builder.agent;
        this.at = builder.at;
        this.data = Utils.copyMap(builder.data);
        this.kind = builder.kind;
        this.onBehalfOf = builder.onBehalfOf;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ChangeEventView}.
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
        builder.actorId = actorId;
        builder.actorKind = actorKind;
        builder.agent = agent;
        builder.at = at;
        builder.data = Utils.mutableMap(data);
        builder.kind = kind;
        builder.onBehalfOf = onBehalfOf;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code actor_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> actorId() {
        return actorId.asOptional();
    }

    /**
     * <code>human</code>, <code>ai</code>, <code>forge</code> or <code>system</code>.
     *
     * @return the value, never null
     */
    public String actorKind() {
        return Utils.required(actorKind, "actor_kind");
    }

    /**
     * The {@code agent} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<EventAgent> agent() {
        return agent.asOptional();
    }

    /**
     * The {@code at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime at() {
        return Utils.required(at, "at");
    }

    /**
     * The {@code data} property.
     *
     * @return the value, never null
     */
    public Map<String, Object> data() {
        return Utils.required(data, "data");
    }

    /**
     * The {@code kind} property.
     *
     * @return the value, never null
     */
    public String kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * The person an AI or a system step acted for.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> onBehalfOf() {
        return onBehalfOf.asOptional();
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
        ChangeEventView that = (ChangeEventView) o;
        return Objects.equals(actorId, that.actorId)
                && Objects.equals(actorKind, that.actorKind)
                && Objects.equals(agent, that.agent)
                && Objects.equals(at, that.at)
                && Objects.equals(data, that.data)
                && Objects.equals(kind, that.kind)
                && Objects.equals(onBehalfOf, that.onBehalfOf)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                actorId, actorKind, agent, at, data, kind, onBehalfOf, additionalProperties);
    }

    @Override
    public String toString() {
        return "ChangeEventView{"
                + "actorId="
                + actorId
                + ", actorKind="
                + actorKind
                + ", agent="
                + agent
                + ", at="
                + at
                + ", data="
                + data
                + ", kind="
                + kind
                + ", onBehalfOf="
                + onBehalfOf
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ChangeEventView}. */
    public static final class Builder {
        private JsonField<UUID> actorId = JsonField.missing();
        private String actorKind;
        private JsonField<EventAgent> agent = JsonField.missing();
        private OffsetDateTime at;
        private Map<String, Object> data;
        private String kind;
        private JsonField<UUID> onBehalfOf = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code actor_id} property.
         *
         * @param actorId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder actorId(UUID actorId) {
            this.actorId = JsonField.ofNullable(actorId);
            return this;
        }

        /**
         * <code>human</code>, <code>ai</code>, <code>forge</code> or <code>system</code>.
         *
         * @param actorKind the value
         * @return this builder
         */
        public Builder actorKind(String actorKind) {
            this.actorKind = actorKind;
            return this;
        }

        /**
         * The {@code agent} property.
         *
         * @param agent the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder agent(EventAgent agent) {
            this.agent = JsonField.ofNullable(agent);
            return this;
        }

        /**
         * The {@code at} property.
         *
         * @param at the value
         * @return this builder
         */
        public Builder at(OffsetDateTime at) {
            this.at = at;
            return this;
        }

        /**
         * The {@code data} property.
         *
         * @param data the value
         * @return this builder
         */
        public Builder data(Map<String, Object> data) {
            this.data = Utils.mutableMap(data);
            return this;
        }

        /**
         * Puts an entry in {@code data}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putDataItem(String key, Object item) {
            if (this.data == null) {
                this.data = new LinkedHashMap<>();
            }
            this.data.put(key, item);
            return this;
        }

        /**
         * The {@code kind} property.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(String kind) {
            this.kind = kind;
            return this;
        }

        /**
         * The person an AI or a system step acted for.
         *
         * @param onBehalfOf the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder onBehalfOf(UUID onBehalfOf) {
            this.onBehalfOf = JsonField.ofNullable(onBehalfOf);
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
         * The {@code ChangeEventView}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ChangeEventView build() {
            Utils.checkRequired(actorKind, "actor_kind");
            Utils.checkRequired(at, "at");
            Utils.checkRequired(data, "data");
            Utils.checkRequired(kind, "kind");
            return new ChangeEventView(this);
        }
    }

    /**
     * Parse {@code json} as {@code ChangeEventView}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ChangeEventView fromJson(String json) {
        return Utils.parse(json, ChangeEventView.class);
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
