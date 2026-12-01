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

/**
 * The sandbox's network: what its profile opens and what was refused.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CodeSessionNetwork {
    @JsonProperty("access")
    private CodeNetworkAccessDto access;

    @JsonProperty("allowed")
    private List<String> allowed;

    @JsonProperty("always_allowed")
    private List<CodeAlwaysAllowedDto> alwaysAllowed;

    @JsonProperty("blocked")
    private List<CodeBlockedDestination> blocked;

    @JsonProperty("blocked_available")
    private Boolean blockedAvailable;

    @JsonProperty("package_managers")
    private Boolean packageManagers;

    @JsonProperty("window_secs")
    private Long windowSecs;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CodeSessionNetwork() {}

    private CodeSessionNetwork(Builder builder) {
        this.access = builder.access;
        this.allowed = Utils.copyList(builder.allowed);
        this.alwaysAllowed = Utils.copyList(builder.alwaysAllowed);
        this.blocked = Utils.copyList(builder.blocked);
        this.blockedAvailable = builder.blockedAvailable;
        this.packageManagers = builder.packageManagers;
        this.windowSecs = builder.windowSecs;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CodeSessionNetwork}.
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
        builder.access = access;
        builder.allowed = Utils.mutableList(allowed);
        builder.alwaysAllowed = Utils.mutableList(alwaysAllowed);
        builder.blocked = Utils.mutableList(blocked);
        builder.blockedAvailable = blockedAvailable;
        builder.packageManagers = packageManagers;
        builder.windowSecs = windowSecs;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code access} property.
     *
     * @return the value, never null
     */
    public CodeNetworkAccessDto access() {
        return Utils.required(access, "access");
    }

    /**
     * Internet hosts the policy allows, as the operator applied it.
     *
     * @return the value, never null
     */
    public List<String> allowed() {
        return Utils.required(allowed, "allowed");
    }

    /**
     * The {@code always_allowed} property.
     *
     * @return the value, never null
     */
    public List<CodeAlwaysAllowedDto> alwaysAllowed() {
        return Utils.required(alwaysAllowed, "always_allowed");
    }

    /**
     * Refused destinations over the last <code>window_secs</code>, most recent first.
     *
     * @return the value, never null
     */
    public List<CodeBlockedDestination> blocked() {
        return Utils.required(blocked, "blocked");
    }

    /**
     * <code>false</code> when flow visibility (Cilium Hubble) is off or did not answer: <code>
     * blocked</code> is then empty without meaning nothing was refused.
     *
     * @return the value, never null
     */
    public Boolean blockedAvailable() {
        return Utils.required(blockedAvailable, "blocked_available");
    }

    /**
     * The curated package registries are reachable.
     *
     * @return the value, never null
     */
    public Boolean packageManagers() {
        return Utils.required(packageManagers, "package_managers");
    }

    /**
     * The {@code window_secs} property.
     *
     * @return the value, never null
     */
    public Long windowSecs() {
        return Utils.required(windowSecs, "window_secs");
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
        CodeSessionNetwork that = (CodeSessionNetwork) o;
        return Objects.equals(access, that.access)
                && Objects.equals(allowed, that.allowed)
                && Objects.equals(alwaysAllowed, that.alwaysAllowed)
                && Objects.equals(blocked, that.blocked)
                && Objects.equals(blockedAvailable, that.blockedAvailable)
                && Objects.equals(packageManagers, that.packageManagers)
                && Objects.equals(windowSecs, that.windowSecs)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                access,
                allowed,
                alwaysAllowed,
                blocked,
                blockedAvailable,
                packageManagers,
                windowSecs,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CodeSessionNetwork{"
                + "access="
                + access
                + ", allowed="
                + allowed
                + ", alwaysAllowed="
                + alwaysAllowed
                + ", blocked="
                + blocked
                + ", blockedAvailable="
                + blockedAvailable
                + ", packageManagers="
                + packageManagers
                + ", windowSecs="
                + windowSecs
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CodeSessionNetwork}. */
    public static final class Builder {
        private CodeNetworkAccessDto access;
        private List<String> allowed;
        private List<CodeAlwaysAllowedDto> alwaysAllowed;
        private List<CodeBlockedDestination> blocked;
        private Boolean blockedAvailable;
        private Boolean packageManagers;
        private Long windowSecs;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code access} property.
         *
         * @param access the value
         * @return this builder
         */
        public Builder access(CodeNetworkAccessDto access) {
            this.access = access;
            return this;
        }

        /**
         * Internet hosts the policy allows, as the operator applied it.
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
         * The {@code always_allowed} property.
         *
         * @param alwaysAllowed the value
         * @return this builder
         */
        public Builder alwaysAllowed(List<CodeAlwaysAllowedDto> alwaysAllowed) {
            this.alwaysAllowed = Utils.mutableList(alwaysAllowed);
            return this;
        }

        /**
         * Adds an item to {@code always_allowed}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addAlwaysAllowedItem(CodeAlwaysAllowedDto item) {
            if (this.alwaysAllowed == null) {
                this.alwaysAllowed = new ArrayList<>();
            }
            this.alwaysAllowed.add(item);
            return this;
        }

        /**
         * Refused destinations over the last <code>window_secs</code>, most recent first.
         *
         * @param blocked the value
         * @return this builder
         */
        public Builder blocked(List<CodeBlockedDestination> blocked) {
            this.blocked = Utils.mutableList(blocked);
            return this;
        }

        /**
         * Adds an item to {@code blocked}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addBlockedItem(CodeBlockedDestination item) {
            if (this.blocked == null) {
                this.blocked = new ArrayList<>();
            }
            this.blocked.add(item);
            return this;
        }

        /**
         * <code>false</code> when flow visibility (Cilium Hubble) is off or did not answer: <code>
         * blocked</code> is then empty without meaning nothing was refused.
         *
         * @param blockedAvailable the value
         * @return this builder
         */
        public Builder blockedAvailable(Boolean blockedAvailable) {
            this.blockedAvailable = blockedAvailable;
            return this;
        }

        /**
         * The curated package registries are reachable.
         *
         * @param packageManagers the value
         * @return this builder
         */
        public Builder packageManagers(Boolean packageManagers) {
            this.packageManagers = packageManagers;
            return this;
        }

        /**
         * The {@code window_secs} property.
         *
         * @param windowSecs the value
         * @return this builder
         */
        public Builder windowSecs(Long windowSecs) {
            this.windowSecs = windowSecs;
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
         * The {@code CodeSessionNetwork}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CodeSessionNetwork build() {
            Utils.checkRequired(access, "access");
            Utils.checkRequired(allowed, "allowed");
            Utils.checkRequired(alwaysAllowed, "always_allowed");
            Utils.checkRequired(blocked, "blocked");
            Utils.checkRequired(blockedAvailable, "blocked_available");
            Utils.checkRequired(packageManagers, "package_managers");
            Utils.checkRequired(windowSecs, "window_secs");
            return new CodeSessionNetwork(this);
        }
    }

    /**
     * Parse {@code json} as {@code CodeSessionNetwork}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CodeSessionNetwork fromJson(String json) {
        return Utils.parse(json, CodeSessionNetwork.class);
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
