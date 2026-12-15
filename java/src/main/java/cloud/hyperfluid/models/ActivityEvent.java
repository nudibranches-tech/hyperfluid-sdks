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
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * One row of the Activity.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ActivityEvent {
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

    @JsonProperty("carried")
    private List<UUID> carried;

    @JsonProperty("change")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ActivityChange> change = JsonField.missing();

    @JsonProperty("data")
    private Map<String, Object> data;

    @JsonProperty("environment")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<EnvironmentKind> environment = JsonField.missing();

    @JsonProperty("from_release")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ReleaseRef> fromRelease = JsonField.missing();

    @JsonProperty("kind")
    private String kind;

    @JsonProperty("on_behalf_of")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> onBehalfOf = JsonField.missing();

    @JsonProperty("release")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ReleaseRef> release = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ActivityEvent() {}

    private ActivityEvent(Builder builder) {
        this.actorId = builder.actorId;
        this.actorKind = builder.actorKind;
        this.agent = builder.agent;
        this.at = builder.at;
        this.carried = Utils.copyList(builder.carried);
        this.change = builder.change;
        this.data = Utils.copyMap(builder.data);
        this.environment = builder.environment;
        this.fromRelease = builder.fromRelease;
        this.kind = builder.kind;
        this.onBehalfOf = builder.onBehalfOf;
        this.release = builder.release;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ActivityEvent}.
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
        builder.carried = Utils.mutableList(carried);
        builder.change = change;
        builder.data = Utils.mutableMap(data);
        builder.environment = environment;
        builder.fromRelease = fromRelease;
        builder.kind = kind;
        builder.onBehalfOf = onBehalfOf;
        builder.release = release;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Absent when nothing recorded who.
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
     * The Changes the release carries, on a release's row: a Change's filter shows how it went
     * live.
     *
     * @return the value, never null
     */
    public List<UUID> carried() {
        return Utils.required(carried, "carried");
    }

    /**
     * The {@code change} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ActivityChange> change() {
        return change.asOptional();
    }

    /**
     * What the kind needs to be put into words (a Change's event data as recorded).
     *
     * @return the value, never null
     */
    public Map<String, Object> data() {
        return Utils.required(data, "data");
    }

    /**
     * The {@code environment} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<EnvironmentKind> environment() {
        return environment.asOptional();
    }

    /**
     * The {@code from_release} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ReleaseRef> fromRelease() {
        return fromRelease.asOptional();
    }

    /**
     * A Change's event kind (<code>created</code>, <code>approved</code>, <code>applied</code>…),
     * or one of the release's: <code>release_cut</code>, <code>release_built</code>, <code>
     * release_failed</code>, <code>pinned</code>, <code>returned</code>, <code>checks_run</code>,
     * <code>signed_off</code>.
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
     * The {@code release} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ReleaseRef> release() {
        return release.asOptional();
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
        ActivityEvent that = (ActivityEvent) o;
        return Objects.equals(actorId, that.actorId)
                && Objects.equals(actorKind, that.actorKind)
                && Objects.equals(agent, that.agent)
                && Objects.equals(at, that.at)
                && Objects.equals(carried, that.carried)
                && Objects.equals(change, that.change)
                && Objects.equals(data, that.data)
                && Objects.equals(environment, that.environment)
                && Objects.equals(fromRelease, that.fromRelease)
                && Objects.equals(kind, that.kind)
                && Objects.equals(onBehalfOf, that.onBehalfOf)
                && Objects.equals(release, that.release)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                actorId,
                actorKind,
                agent,
                at,
                carried,
                change,
                data,
                environment,
                fromRelease,
                kind,
                onBehalfOf,
                release,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ActivityEvent{"
                + "actorId="
                + actorId
                + ", actorKind="
                + actorKind
                + ", agent="
                + agent
                + ", at="
                + at
                + ", carried="
                + carried
                + ", change="
                + change
                + ", data="
                + data
                + ", environment="
                + environment
                + ", fromRelease="
                + fromRelease
                + ", kind="
                + kind
                + ", onBehalfOf="
                + onBehalfOf
                + ", release="
                + release
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ActivityEvent}. */
    public static final class Builder {
        private JsonField<UUID> actorId = JsonField.missing();
        private String actorKind;
        private JsonField<EventAgent> agent = JsonField.missing();
        private OffsetDateTime at;
        private List<UUID> carried;
        private JsonField<ActivityChange> change = JsonField.missing();
        private Map<String, Object> data;
        private JsonField<EnvironmentKind> environment = JsonField.missing();
        private JsonField<ReleaseRef> fromRelease = JsonField.missing();
        private String kind;
        private JsonField<UUID> onBehalfOf = JsonField.missing();
        private JsonField<ReleaseRef> release = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Absent when nothing recorded who.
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
         * The Changes the release carries, on a release's row: a Change's filter shows how it went
         * live.
         *
         * @param carried the value
         * @return this builder
         */
        public Builder carried(List<UUID> carried) {
            this.carried = Utils.mutableList(carried);
            return this;
        }

        /**
         * Adds an item to {@code carried}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addCarriedItem(UUID item) {
            if (this.carried == null) {
                this.carried = new ArrayList<>();
            }
            this.carried.add(item);
            return this;
        }

        /**
         * The {@code change} property.
         *
         * @param change the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder change(ActivityChange change) {
            this.change = JsonField.ofNullable(change);
            return this;
        }

        /**
         * What the kind needs to be put into words (a Change's event data as recorded).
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
         * The {@code environment} property.
         *
         * @param environment the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder environment(EnvironmentKind environment) {
            this.environment = JsonField.ofNullable(environment);
            return this;
        }

        /**
         * The {@code from_release} property.
         *
         * @param fromRelease the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder fromRelease(ReleaseRef fromRelease) {
            this.fromRelease = JsonField.ofNullable(fromRelease);
            return this;
        }

        /**
         * A Change's event kind (<code>created</code>, <code>approved</code>, <code>applied</code>
         * …), or one of the release's: <code>release_cut</code>, <code>release_built</code>, <code>
         * release_failed</code>, <code>pinned</code>, <code>returned</code>, <code>checks_run
         * </code>, <code>signed_off</code>.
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
         * The {@code release} property.
         *
         * @param release the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder release(ReleaseRef release) {
            this.release = JsonField.ofNullable(release);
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
         * The {@code ActivityEvent}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ActivityEvent build() {
            Utils.checkRequired(actorKind, "actor_kind");
            Utils.checkRequired(at, "at");
            Utils.checkRequired(carried, "carried");
            Utils.checkRequired(data, "data");
            Utils.checkRequired(kind, "kind");
            return new ActivityEvent(this);
        }
    }

    /**
     * Parse {@code json} as {@code ActivityEvent}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ActivityEvent fromJson(String json) {
        return Utils.parse(json, ActivityEvent.class);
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
