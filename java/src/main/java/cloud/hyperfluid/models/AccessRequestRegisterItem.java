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
 * One line of the register: a request, or a change of access made outside one.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AccessRequestRegisterItem {
    @JsonProperty("applied_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> appliedAt = JsonField.missing();

    @JsonProperty("approvals")
    private Integer approvals;

    @JsonProperty("approvers")
    private List<RegisterPerson> approvers;

    @JsonProperty("closure")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> closure = JsonField.missing();

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("decided_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> decidedAt = JsonField.missing();

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("kind")
    private String kind;

    @JsonProperty("organization_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> organizationName = JsonField.missing();

    @JsonProperty("payload")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<RequestPayload> payload = JsonField.missing();

    @JsonProperty("person")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<RegisterPerson> person = JsonField.missing();

    @JsonProperty("required_approvals")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> requiredApprovals = JsonField.missing();

    @JsonProperty("route")
    private RegisterRoute route;

    @JsonProperty("rule_key")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> ruleKey = JsonField.missing();

    @JsonProperty("state")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> state = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AccessRequestRegisterItem() {}

    private AccessRequestRegisterItem(Builder builder) {
        this.appliedAt = builder.appliedAt;
        this.approvals = builder.approvals;
        this.approvers = Utils.copyList(builder.approvers);
        this.closure = builder.closure;
        this.createdAt = builder.createdAt;
        this.decidedAt = builder.decidedAt;
        this.id = builder.id;
        this.kind = builder.kind;
        this.organizationName = builder.organizationName;
        this.payload = builder.payload;
        this.person = builder.person;
        this.requiredApprovals = builder.requiredApprovals;
        this.route = builder.route;
        this.ruleKey = builder.ruleKey;
        this.state = builder.state;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AccessRequestRegisterItem}.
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
        builder.appliedAt = appliedAt;
        builder.approvals = approvals;
        builder.approvers = Utils.mutableList(approvers);
        builder.closure = closure;
        builder.createdAt = createdAt;
        builder.decidedAt = decidedAt;
        builder.id = id;
        builder.kind = kind;
        builder.organizationName = organizationName;
        builder.payload = payload;
        builder.person = person;
        builder.requiredApprovals = requiredApprovals;
        builder.route = route;
        builder.ruleKey = ruleKey;
        builder.state = state;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code applied_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> appliedAt() {
        return appliedAt.asOptional();
    }

    /**
     * Approvals that count.
     *
     * @return the value, never null
     */
    public Integer approvals() {
        return Utils.required(approvals, "approvals");
    }

    /**
     * The {@code approvers} property.
     *
     * @return the value, never null
     */
    public List<RegisterPerson> approvers() {
        return Utils.required(approvers, "approvers");
    }

    /**
     * The {@code closure} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> closure() {
        return closure.asOptional();
    }

    /**
     * The {@code created_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime createdAt() {
        return Utils.required(createdAt, "created_at");
    }

    /**
     * The {@code decided_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> decidedAt() {
        return decidedAt.asOptional();
    }

    /**
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public UUID id() {
        return Utils.required(id, "id");
    }

    /**
     * The request kind, or the kind of direct change.
     *
     * @return the value, never null
     */
    public String kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * The organization's name when the entry was recorded: it survives the organization's deletion.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> organizationName() {
        return organizationName.asOptional();
    }

    /**
     * The {@code payload} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<RequestPayload> payload() {
        return payload.asOptional();
    }

    /**
     * The {@code person} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<RegisterPerson> person() {
        return person.asOptional();
    }

    /**
     * The {@code required_approvals} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> requiredApprovals() {
        return requiredApprovals.asOptional();
    }

    /**
     * The {@code route} property.
     *
     * @return the value, never null
     */
    public RegisterRoute route() {
        return Utils.required(route, "route");
    }

    /**
     * The {@code rule_key} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> ruleKey() {
        return ruleKey.asOptional();
    }

    /**
     * The request's state; absent for a direct change.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> state() {
        return state.asOptional();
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
        AccessRequestRegisterItem that = (AccessRequestRegisterItem) o;
        return Objects.equals(appliedAt, that.appliedAt)
                && Objects.equals(approvals, that.approvals)
                && Objects.equals(approvers, that.approvers)
                && Objects.equals(closure, that.closure)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(decidedAt, that.decidedAt)
                && Objects.equals(id, that.id)
                && Objects.equals(kind, that.kind)
                && Objects.equals(organizationName, that.organizationName)
                && Objects.equals(payload, that.payload)
                && Objects.equals(person, that.person)
                && Objects.equals(requiredApprovals, that.requiredApprovals)
                && Objects.equals(route, that.route)
                && Objects.equals(ruleKey, that.ruleKey)
                && Objects.equals(state, that.state)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                appliedAt,
                approvals,
                approvers,
                closure,
                createdAt,
                decidedAt,
                id,
                kind,
                organizationName,
                payload,
                person,
                requiredApprovals,
                route,
                ruleKey,
                state,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "AccessRequestRegisterItem{"
                + "appliedAt="
                + appliedAt
                + ", approvals="
                + approvals
                + ", approvers="
                + approvers
                + ", closure="
                + closure
                + ", createdAt="
                + createdAt
                + ", decidedAt="
                + decidedAt
                + ", id="
                + id
                + ", kind="
                + kind
                + ", organizationName="
                + organizationName
                + ", payload="
                + payload
                + ", person="
                + person
                + ", requiredApprovals="
                + requiredApprovals
                + ", route="
                + route
                + ", ruleKey="
                + ruleKey
                + ", state="
                + state
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AccessRequestRegisterItem}. */
    public static final class Builder {
        private JsonField<OffsetDateTime> appliedAt = JsonField.missing();
        private Integer approvals;
        private List<RegisterPerson> approvers;
        private JsonField<String> closure = JsonField.missing();
        private OffsetDateTime createdAt;
        private JsonField<OffsetDateTime> decidedAt = JsonField.missing();
        private UUID id;
        private String kind;
        private JsonField<String> organizationName = JsonField.missing();
        private JsonField<RequestPayload> payload = JsonField.missing();
        private JsonField<RegisterPerson> person = JsonField.missing();
        private JsonField<Integer> requiredApprovals = JsonField.missing();
        private RegisterRoute route;
        private JsonField<String> ruleKey = JsonField.missing();
        private JsonField<String> state = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code applied_at} property.
         *
         * @param appliedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder appliedAt(OffsetDateTime appliedAt) {
            this.appliedAt = JsonField.ofNullable(appliedAt);
            return this;
        }

        /**
         * Approvals that count.
         *
         * @param approvals the value
         * @return this builder
         */
        public Builder approvals(Integer approvals) {
            this.approvals = approvals;
            return this;
        }

        /**
         * The {@code approvers} property.
         *
         * @param approvers the value
         * @return this builder
         */
        public Builder approvers(List<RegisterPerson> approvers) {
            this.approvers = Utils.mutableList(approvers);
            return this;
        }

        /**
         * Adds an item to {@code approvers}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addApproversItem(RegisterPerson item) {
            if (this.approvers == null) {
                this.approvers = new ArrayList<>();
            }
            this.approvers.add(item);
            return this;
        }

        /**
         * The {@code closure} property.
         *
         * @param closure the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder closure(String closure) {
            this.closure = JsonField.ofNullable(closure);
            return this;
        }

        /**
         * The {@code created_at} property.
         *
         * @param createdAt the value
         * @return this builder
         */
        public Builder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * The {@code decided_at} property.
         *
         * @param decidedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder decidedAt(OffsetDateTime decidedAt) {
            this.decidedAt = JsonField.ofNullable(decidedAt);
            return this;
        }

        /**
         * The {@code id} property.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(UUID id) {
            this.id = id;
            return this;
        }

        /**
         * The request kind, or the kind of direct change.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(String kind) {
            this.kind = kind;
            return this;
        }

        /**
         * The organization's name when the entry was recorded: it survives the organization's
         * deletion.
         *
         * @param organizationName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder organizationName(String organizationName) {
            this.organizationName = JsonField.ofNullable(organizationName);
            return this;
        }

        /**
         * The {@code payload} property.
         *
         * @param payload the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder payload(RequestPayload payload) {
            this.payload = JsonField.ofNullable(payload);
            return this;
        }

        /**
         * The {@code person} property.
         *
         * @param person the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder person(RegisterPerson person) {
            this.person = JsonField.ofNullable(person);
            return this;
        }

        /**
         * The {@code required_approvals} property.
         *
         * @param requiredApprovals the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder requiredApprovals(Integer requiredApprovals) {
            this.requiredApprovals = JsonField.ofNullable(requiredApprovals);
            return this;
        }

        /**
         * The {@code route} property.
         *
         * @param route the value
         * @return this builder
         */
        public Builder route(RegisterRoute route) {
            this.route = route;
            return this;
        }

        /**
         * The {@code rule_key} property.
         *
         * @param ruleKey the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder ruleKey(String ruleKey) {
            this.ruleKey = JsonField.ofNullable(ruleKey);
            return this;
        }

        /**
         * The request's state; absent for a direct change.
         *
         * @param state the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder state(String state) {
            this.state = JsonField.ofNullable(state);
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
         * The {@code AccessRequestRegisterItem}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AccessRequestRegisterItem build() {
            Utils.checkRequired(approvals, "approvals");
            Utils.checkRequired(approvers, "approvers");
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(route, "route");
            return new AccessRequestRegisterItem(this);
        }
    }

    /**
     * Parse {@code json} as {@code AccessRequestRegisterItem}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AccessRequestRegisterItem fromJson(String json) {
        return Utils.parse(json, AccessRequestRegisterItem.class);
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
