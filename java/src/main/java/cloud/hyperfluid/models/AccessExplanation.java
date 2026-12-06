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
 * Whether you may do something, and if not, why and what asking involves. About your own access
 * only; a resource you cannot read and one that does not exist get the same answer.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AccessExplanation {
    @JsonProperty("action")
    private String action;

    @JsonProperty("allowed")
    private Boolean allowed;

    @JsonProperty("approver_count")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> approverCount = JsonField.missing();

    @JsonProperty("min_role")
    private SystemRole minRole;

    @JsonProperty("my_roles_here")
    private List<String> myRolesHere;

    @JsonProperty("open_request")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OpenRequestRefView> openRequest = JsonField.missing();

    @JsonProperty("reason")
    private ExplainReason reason;

    @JsonProperty("requestable")
    private Boolean requestable;

    @JsonProperty("resource_id")
    private String resourceId;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AccessExplanation() {}

    private AccessExplanation(Builder builder) {
        this.action = builder.action;
        this.allowed = builder.allowed;
        this.approverCount = builder.approverCount;
        this.minRole = builder.minRole;
        this.myRolesHere = Utils.copyList(builder.myRolesHere);
        this.openRequest = builder.openRequest;
        this.reason = builder.reason;
        this.requestable = builder.requestable;
        this.resourceId = builder.resourceId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AccessExplanation}.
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
        builder.action = action;
        builder.allowed = allowed;
        builder.approverCount = approverCount;
        builder.minRole = minRole;
        builder.myRolesHere = Utils.mutableList(myRolesHere);
        builder.openRequest = openRequest;
        builder.reason = reason;
        builder.requestable = requestable;
        builder.resourceId = resourceId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code action} property.
     *
     * @return the value, never null
     */
    public String action() {
        return Utils.required(action, "action");
    }

    /**
     * The {@code allowed} property.
     *
     * @return the value, never null
     */
    public Boolean allowed() {
        return Utils.required(allowed, "allowed");
    }

    /**
     * Members other than you who could approve: 0, 1, 2, or 3 for "3 or more". Absent on an
     * environment you cannot read.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> approverCount() {
        return approverCount.asOptional();
    }

    /**
     * The {@code min_role} property.
     *
     * @return the value, never null
     */
    public SystemRole minRole() {
        return Utils.required(minRole, "min_role");
    }

    /**
     * The roles you hold that reach the resource, by name.
     *
     * @return the value, never null
     */
    public List<String> myRolesHere() {
        return Utils.required(myRolesHere, "my_roles_here");
    }

    /**
     * The {@code open_request} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OpenRequestRefView> openRequest() {
        return openRequest.asOptional();
    }

    /**
     * The {@code reason} property.
     *
     * @return the value, never null
     */
    public ExplainReason reason() {
        return Utils.required(reason, "reason");
    }

    /**
     * Asking would open a request.
     *
     * @return the value, never null
     */
    public Boolean requestable() {
        return Utils.required(requestable, "requestable");
    }

    /**
     * The {@code resource_id} property.
     *
     * @return the value, never null
     */
    public String resourceId() {
        return Utils.required(resourceId, "resource_id");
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
        AccessExplanation that = (AccessExplanation) o;
        return Objects.equals(action, that.action)
                && Objects.equals(allowed, that.allowed)
                && Objects.equals(approverCount, that.approverCount)
                && Objects.equals(minRole, that.minRole)
                && Objects.equals(myRolesHere, that.myRolesHere)
                && Objects.equals(openRequest, that.openRequest)
                && Objects.equals(reason, that.reason)
                && Objects.equals(requestable, that.requestable)
                && Objects.equals(resourceId, that.resourceId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                action,
                allowed,
                approverCount,
                minRole,
                myRolesHere,
                openRequest,
                reason,
                requestable,
                resourceId,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "AccessExplanation{"
                + "action="
                + action
                + ", allowed="
                + allowed
                + ", approverCount="
                + approverCount
                + ", minRole="
                + minRole
                + ", myRolesHere="
                + myRolesHere
                + ", openRequest="
                + openRequest
                + ", reason="
                + reason
                + ", requestable="
                + requestable
                + ", resourceId="
                + resourceId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AccessExplanation}. */
    public static final class Builder {
        private String action;
        private Boolean allowed;
        private JsonField<Integer> approverCount = JsonField.missing();
        private SystemRole minRole;
        private List<String> myRolesHere;
        private JsonField<OpenRequestRefView> openRequest = JsonField.missing();
        private ExplainReason reason;
        private Boolean requestable;
        private String resourceId;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code action} property.
         *
         * @param action the value
         * @return this builder
         */
        public Builder action(String action) {
            this.action = action;
            return this;
        }

        /**
         * The {@code allowed} property.
         *
         * @param allowed the value
         * @return this builder
         */
        public Builder allowed(Boolean allowed) {
            this.allowed = allowed;
            return this;
        }

        /**
         * Members other than you who could approve: 0, 1, 2, or 3 for "3 or more". Absent on an
         * environment you cannot read.
         *
         * @param approverCount the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder approverCount(Integer approverCount) {
            this.approverCount = JsonField.ofNullable(approverCount);
            return this;
        }

        /**
         * The {@code min_role} property.
         *
         * @param minRole the value
         * @return this builder
         */
        public Builder minRole(SystemRole minRole) {
            this.minRole = minRole;
            return this;
        }

        /**
         * The roles you hold that reach the resource, by name.
         *
         * @param myRolesHere the value
         * @return this builder
         */
        public Builder myRolesHere(List<String> myRolesHere) {
            this.myRolesHere = Utils.mutableList(myRolesHere);
            return this;
        }

        /**
         * Adds an item to {@code my_roles_here}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addMyRolesHereItem(String item) {
            if (this.myRolesHere == null) {
                this.myRolesHere = new ArrayList<>();
            }
            this.myRolesHere.add(item);
            return this;
        }

        /**
         * The {@code open_request} property.
         *
         * @param openRequest the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder openRequest(OpenRequestRefView openRequest) {
            this.openRequest = JsonField.ofNullable(openRequest);
            return this;
        }

        /**
         * The {@code reason} property.
         *
         * @param reason the value
         * @return this builder
         */
        public Builder reason(ExplainReason reason) {
            this.reason = reason;
            return this;
        }

        /**
         * Asking would open a request.
         *
         * @param requestable the value
         * @return this builder
         */
        public Builder requestable(Boolean requestable) {
            this.requestable = requestable;
            return this;
        }

        /**
         * The {@code resource_id} property.
         *
         * @param resourceId the value
         * @return this builder
         */
        public Builder resourceId(String resourceId) {
            this.resourceId = resourceId;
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
         * The {@code AccessExplanation}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AccessExplanation build() {
            Utils.checkRequired(action, "action");
            Utils.checkRequired(allowed, "allowed");
            Utils.checkRequired(minRole, "min_role");
            Utils.checkRequired(myRolesHere, "my_roles_here");
            Utils.checkRequired(reason, "reason");
            Utils.checkRequired(requestable, "requestable");
            Utils.checkRequired(resourceId, "resource_id");
            return new AccessExplanation(this);
        }
    }

    /**
     * Parse {@code json} as {@code AccessExplanation}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AccessExplanation fromJson(String json) {
        return Utils.parse(json, AccessExplanation.class);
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
