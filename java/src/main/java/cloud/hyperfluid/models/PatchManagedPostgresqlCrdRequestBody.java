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
import java.util.UUID;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PatchManagedPostgresqlCrdRequestBody {
    @JsonProperty("backup_placement")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<BackupPlacement> backupPlacement = JsonField.missing();

    @JsonProperty("backup_policy")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<BackupPolicy> backupPolicy = JsonField.missing();

    @JsonProperty("backup_target_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> backupTargetId = JsonField.missing();

    @JsonProperty("configuration")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Configuration> configuration = JsonField.missing();

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("egress")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<WorkloadEgress> egress = JsonField.missing();

    @JsonProperty("expose_to_internet")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> exposeToInternet = JsonField.missing();

    @JsonProperty("identity_login")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> identityLogin = JsonField.missing();

    @JsonProperty("node_tier")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<NodeTier> nodeTier = JsonField.missing();

    @JsonProperty("pitr")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<PitrRequest> pitr = JsonField.missing();

    @JsonProperty("placement")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<PlacementEditDto> placement = JsonField.missing();

    @JsonProperty("port_forward")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> portForward = JsonField.missing();

    @JsonProperty("storage_capacity")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> storageCapacity = JsonField.missing();

    @JsonProperty("tags")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<String>> tags = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PatchManagedPostgresqlCrdRequestBody() {}

    private PatchManagedPostgresqlCrdRequestBody(Builder builder) {
        this.backupPlacement = builder.backupPlacement;
        this.backupPolicy = builder.backupPolicy;
        this.backupTargetId = builder.backupTargetId;
        this.configuration = builder.configuration;
        this.description = builder.description;
        this.egress = builder.egress;
        this.exposeToInternet = builder.exposeToInternet;
        this.identityLogin = builder.identityLogin;
        this.nodeTier = builder.nodeTier;
        this.pitr = builder.pitr;
        this.placement = builder.placement;
        this.portForward = builder.portForward;
        this.storageCapacity = builder.storageCapacity;
        this.tags = builder.tags.map(Utils::copyList);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PatchManagedPostgresqlCrdRequestBody}.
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
        builder.backupPlacement = backupPlacement;
        builder.backupPolicy = backupPolicy;
        builder.backupTargetId = backupTargetId;
        builder.configuration = configuration;
        builder.description = description;
        builder.egress = egress;
        builder.exposeToInternet = exposeToInternet;
        builder.identityLogin = identityLogin;
        builder.nodeTier = nodeTier;
        builder.pitr = pitr;
        builder.placement = placement;
        builder.portForward = portForward;
        builder.storageCapacity = storageCapacity;
        builder.tags = tags.map(Utils::mutableList);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code backup_placement} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<BackupPlacement> backupPlacement() {
        return backupPlacement.asOptional();
    }

    /**
     * The {@code backup_policy} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<BackupPolicy> backupPolicy() {
        return backupPolicy.asOptional();
    }

    /**
     * Attach a backup target (by id) to a database that has none yet, which enables its backups.
     * Refused with 409 once it archives somewhere: moving it would strand its backups on the old
     * target. Re-sending the current target is a no-op. Absent leaves the current target unchanged.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> backupTargetId() {
        return backupTargetId.asOptional();
    }

    /**
     * The {@code configuration} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Configuration> configuration() {
        return configuration.asOptional();
    }

    /**
     * Optional description
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> description() {
        return description.asOptional();
    }

    /**
     * The {@code egress} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<WorkloadEgress> egress() {
        return egress.asOptional();
    }

    /**
     * When false, no external NodePort Service is created and no public endpoint is published.
     * Flippable after creation.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> exposeToInternet() {
        return exposeToInternet.asOptional();
    }

    /**
     * <code>true</code> lets the organization's members who hold <code>managed_postgresql:sql_read
     * </code> or <code>managed_postgresql:sql_write</code> on this database sign in to it with
     * their own account; <code>false</code> takes the field off the resource. Either way the
     * instances restart one at a time. Absent leaves it unchanged. <code>true</code> needs
     * PostgreSQL or PostGIS 18 and the organization's <code>managed_postgresql_identity_login
     * </code> security rule; <code>false</code> is always accepted.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> identityLogin() {
        return identityLogin.asOptional();
    }

    /**
     * The {@code node_tier} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<NodeTier> nodeTier() {
        return nodeTier.asOptional();
    }

    /**
     * The {@code pitr} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<PitrRequest> pitr() {
        return pitr.asOptional();
    }

    /**
     * The {@code placement} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<PlacementEditDto> placement() {
        return placement.asOptional();
    }

    /**
     * <code>true</code> lets principals holding <code>managed_postgresql:port_forward</code> on
     * this database open <code>hfctl port-forward</code> tunnels to its PostgreSQL port; <code>
     * false</code> turns it off (written to the resource as <code>false</code>). Absent leaves it
     * unchanged. <code>true</code> is refused with 403 <code>PORT_FORWARD_DISABLED</code> while the
     * platform administrator keeps the <code>managed_postgresql_port_forward</code> security rule
     * off; <code>false</code> is always accepted.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> portForward() {
        return portForward.asOptional();
    }

    /**
     * Storage capacity in GB (1-30)
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> storageCapacity() {
        return storageCapacity.asOptional();
    }

    /**
     * User-defined tags
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<String>> tags() {
        return tags.asOptional();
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
        PatchManagedPostgresqlCrdRequestBody that = (PatchManagedPostgresqlCrdRequestBody) o;
        return Objects.equals(backupPlacement, that.backupPlacement)
                && Objects.equals(backupPolicy, that.backupPolicy)
                && Objects.equals(backupTargetId, that.backupTargetId)
                && Objects.equals(configuration, that.configuration)
                && Objects.equals(description, that.description)
                && Objects.equals(egress, that.egress)
                && Objects.equals(exposeToInternet, that.exposeToInternet)
                && Objects.equals(identityLogin, that.identityLogin)
                && Objects.equals(nodeTier, that.nodeTier)
                && Objects.equals(pitr, that.pitr)
                && Objects.equals(placement, that.placement)
                && Objects.equals(portForward, that.portForward)
                && Objects.equals(storageCapacity, that.storageCapacity)
                && Objects.equals(tags, that.tags)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                backupPlacement,
                backupPolicy,
                backupTargetId,
                configuration,
                description,
                egress,
                exposeToInternet,
                identityLogin,
                nodeTier,
                pitr,
                placement,
                portForward,
                storageCapacity,
                tags,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "PatchManagedPostgresqlCrdRequestBody{"
                + "backupPlacement="
                + backupPlacement
                + ", backupPolicy="
                + backupPolicy
                + ", backupTargetId="
                + backupTargetId
                + ", configuration="
                + configuration
                + ", description="
                + description
                + ", egress="
                + egress
                + ", exposeToInternet="
                + exposeToInternet
                + ", identityLogin="
                + identityLogin
                + ", nodeTier="
                + nodeTier
                + ", pitr="
                + pitr
                + ", placement="
                + placement
                + ", portForward="
                + portForward
                + ", storageCapacity="
                + storageCapacity
                + ", tags="
                + tags
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PatchManagedPostgresqlCrdRequestBody}. */
    public static final class Builder {
        private JsonField<BackupPlacement> backupPlacement = JsonField.missing();
        private JsonField<BackupPolicy> backupPolicy = JsonField.missing();
        private JsonField<UUID> backupTargetId = JsonField.missing();
        private JsonField<Configuration> configuration = JsonField.missing();
        private JsonField<String> description = JsonField.missing();
        private JsonField<WorkloadEgress> egress = JsonField.missing();
        private JsonField<Boolean> exposeToInternet = JsonField.missing();
        private JsonField<Boolean> identityLogin = JsonField.missing();
        private JsonField<NodeTier> nodeTier = JsonField.missing();
        private JsonField<PitrRequest> pitr = JsonField.missing();
        private JsonField<PlacementEditDto> placement = JsonField.missing();
        private JsonField<Boolean> portForward = JsonField.missing();
        private JsonField<Integer> storageCapacity = JsonField.missing();
        private JsonField<List<String>> tags = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code backup_placement} property.
         *
         * @param backupPlacement the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder backupPlacement(BackupPlacement backupPlacement) {
            this.backupPlacement = JsonField.ofNullable(backupPlacement);
            return this;
        }

        /**
         * The {@code backup_policy} property.
         *
         * @param backupPolicy the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder backupPolicy(BackupPolicy backupPolicy) {
            this.backupPolicy = JsonField.ofNullable(backupPolicy);
            return this;
        }

        /**
         * Attach a backup target (by id) to a database that has none yet, which enables its
         * backups. Refused with 409 once it archives somewhere: moving it would strand its backups
         * on the old target. Re-sending the current target is a no-op. Absent leaves the current
         * target unchanged.
         *
         * @param backupTargetId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder backupTargetId(UUID backupTargetId) {
            this.backupTargetId = JsonField.ofNullable(backupTargetId);
            return this;
        }

        /**
         * The {@code configuration} property.
         *
         * @param configuration the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder configuration(Configuration configuration) {
            this.configuration = JsonField.ofNullable(configuration);
            return this;
        }

        /**
         * Optional description
         *
         * @param description the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder description(String description) {
            this.description = JsonField.ofNullable(description);
            return this;
        }

        /**
         * The {@code egress} property.
         *
         * @param egress the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder egress(WorkloadEgress egress) {
            this.egress = JsonField.ofNullable(egress);
            return this;
        }

        /**
         * When false, no external NodePort Service is created and no public endpoint is published.
         * Flippable after creation.
         *
         * @param exposeToInternet the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder exposeToInternet(Boolean exposeToInternet) {
            this.exposeToInternet = JsonField.ofNullable(exposeToInternet);
            return this;
        }

        /**
         * <code>true</code> lets the organization's members who hold <code>
         * managed_postgresql:sql_read</code> or <code>managed_postgresql:sql_write</code> on this
         * database sign in to it with their own account; <code>false</code> takes the field off the
         * resource. Either way the instances restart one at a time. Absent leaves it unchanged.
         * <code>true</code> needs PostgreSQL or PostGIS 18 and the organization's <code>
         * managed_postgresql_identity_login</code> security rule; <code>false</code> is always
         * accepted.
         *
         * @param identityLogin the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder identityLogin(Boolean identityLogin) {
            this.identityLogin = JsonField.ofNullable(identityLogin);
            return this;
        }

        /**
         * The {@code node_tier} property.
         *
         * @param nodeTier the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder nodeTier(NodeTier nodeTier) {
            this.nodeTier = JsonField.ofNullable(nodeTier);
            return this;
        }

        /**
         * The {@code pitr} property.
         *
         * @param pitr the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder pitr(PitrRequest pitr) {
            this.pitr = JsonField.ofNullable(pitr);
            return this;
        }

        /**
         * The {@code placement} property.
         *
         * @param placement the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder placement(PlacementEditDto placement) {
            this.placement = JsonField.ofNullable(placement);
            return this;
        }

        /**
         * <code>true</code> lets principals holding <code>managed_postgresql:port_forward</code> on
         * this database open <code>hfctl port-forward</code> tunnels to its PostgreSQL port; <code>
         * false</code> turns it off (written to the resource as <code>false</code>). Absent leaves
         * it unchanged. <code>true</code> is refused with 403 <code>PORT_FORWARD_DISABLED</code>
         * while the platform administrator keeps the <code>managed_postgresql_port_forward</code>
         * security rule off; <code>false</code> is always accepted.
         *
         * @param portForward the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder portForward(Boolean portForward) {
            this.portForward = JsonField.ofNullable(portForward);
            return this;
        }

        /**
         * Storage capacity in GB (1-30)
         *
         * @param storageCapacity the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder storageCapacity(Integer storageCapacity) {
            this.storageCapacity = JsonField.ofNullable(storageCapacity);
            return this;
        }

        /**
         * User-defined tags
         *
         * @param tags the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder tags(List<String> tags) {
            this.tags = JsonField.ofNullable(Utils.mutableList(tags));
            return this;
        }

        /**
         * Adds an item to {@code tags}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addTagsItem(String item) {
            List<String> items = this.tags.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.tags = JsonField.ofNullable(items);
            }
            items.add(item);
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
         * The {@code PatchManagedPostgresqlCrdRequestBody}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PatchManagedPostgresqlCrdRequestBody build() {
            return new PatchManagedPostgresqlCrdRequestBody(this);
        }
    }

    /**
     * Parse {@code json} as {@code PatchManagedPostgresqlCrdRequestBody}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PatchManagedPostgresqlCrdRequestBody fromJson(String json) {
        return Utils.parse(json, PatchManagedPostgresqlCrdRequestBody.class);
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
