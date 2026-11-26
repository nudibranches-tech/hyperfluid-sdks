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

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * Audit payload of the platform uplink (ADR-0071). Rows carry no organization and the nil <code>
 * oauth_id</code>: the actor is here.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PlatformUplinkEventLog {
    @JsonProperty("action")
    private PlatformUplinkAction action;

    @JsonProperty("actor")
    private String actor;

    @JsonProperty("actor_email")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> actorEmail = JsonField.missing();

    @JsonProperty("actor_kind")
    private PlatformUplinkActorKind actorKind;

    @JsonProperty("close_code")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> closeCode = JsonField.missing();

    @JsonProperty("data_class")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> dataClass = JsonField.missing();

    @JsonProperty("data_classes")
    private List<String> dataClasses;

    @JsonProperty("day")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<LocalDate> day = JsonField.missing();

    @JsonProperty("endpoint_host")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> endpointHost = JsonField.missing();

    @JsonProperty("generation")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> generation = JsonField.missing();

    @JsonProperty("key_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> keyId = JsonField.missing();

    @JsonProperty("line_count")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> lineCount = JsonField.missing();

    @JsonProperty("organization_count")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> organizationCount = JsonField.missing();

    @JsonProperty("organization_scope")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> organizationScope = JsonField.missing();

    @JsonProperty("part_count")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> partCount = JsonField.missing();

    @JsonProperty("reason")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> reason = JsonField.missing();

    @JsonProperty("revision")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> revision = JsonField.missing();

    @JsonProperty("uplink")
    private String uplink;

    @JsonProperty("uplink_uid")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> uplinkUid = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PlatformUplinkEventLog() {}

    private PlatformUplinkEventLog(Builder builder) {
        this.action = builder.action;
        this.actor = builder.actor;
        this.actorEmail = builder.actorEmail;
        this.actorKind = builder.actorKind;
        this.closeCode = builder.closeCode;
        this.dataClass = builder.dataClass;
        this.dataClasses = Utils.copyList(builder.dataClasses);
        this.day = builder.day;
        this.endpointHost = builder.endpointHost;
        this.generation = builder.generation;
        this.keyId = builder.keyId;
        this.lineCount = builder.lineCount;
        this.organizationCount = builder.organizationCount;
        this.organizationScope = builder.organizationScope;
        this.partCount = builder.partCount;
        this.reason = builder.reason;
        this.revision = builder.revision;
        this.uplink = builder.uplink;
        this.uplinkUid = builder.uplinkUid;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PlatformUplinkEventLog}.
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
        builder.actor = actor;
        builder.actorEmail = actorEmail;
        builder.actorKind = actorKind;
        builder.closeCode = closeCode;
        builder.dataClass = dataClass;
        builder.dataClasses = Utils.mutableList(dataClasses);
        builder.day = day;
        builder.endpointHost = endpointHost;
        builder.generation = generation;
        builder.keyId = keyId;
        builder.lineCount = lineCount;
        builder.organizationCount = organizationCount;
        builder.organizationScope = organizationScope;
        builder.partCount = partCount;
        builder.reason = reason;
        builder.revision = revision;
        builder.uplink = uplink;
        builder.uplinkUid = uplinkUid;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code action} property.
     *
     * @return the value, never null
     */
    public PlatformUplinkAction action() {
        return Utils.required(action, "action");
    }

    /**
     * The platform admin's validated token subject (<code>sub</code>), or the uplink's
     * ServiceAccount username as the token review reported it.
     *
     * @return the value, never null
     */
    public String actor() {
        return Utils.required(actor, "actor");
    }

    /**
     * The platform admin's email when the token carries one: informational, the IdP lets the user
     * change it. Never set for an uplink or the console.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> actorEmail() {
        return actorEmail.asOptional();
    }

    /**
     * The {@code actor_kind} property.
     *
     * @return the value, never null
     */
    public PlatformUplinkActorKind actorKind() {
        return Utils.required(actorKind, "actor_kind");
    }

    /**
     * The {@code close_code} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> closeCode() {
        return closeCode.asOptional();
    }

    /**
     * The class of an <code>uplink_read</code> or <code>day_sent</code> record.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> dataClass() {
        return dataClass.asOptional();
    }

    /**
     * The {@code data_classes} property.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> dataClasses() {
        return Optional.ofNullable(dataClasses);
    }

    /**
     * The {@code day} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<LocalDate> day() {
        return day.asOptional();
    }

    /**
     * The {@code endpoint_host} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> endpointHost() {
        return endpointHost.asOptional();
    }

    /**
     * The {@code generation} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> generation() {
        return generation.asOptional();
    }

    /**
     * The {@code key_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> keyId() {
        return keyId.asOptional();
    }

    /**
     * The {@code line_count} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> lineCount() {
        return lineCount.asOptional();
    }

    /**
     * The {@code organization_count} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> organizationCount() {
        return organizationCount.asOptional();
    }

    /**
     * The {@code organization_scope} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> organizationScope() {
        return organizationScope.asOptional();
    }

    /**
     * The {@code part_count} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> partCount() {
        return partCount.asOptional();
    }

    /**
     * <code>UplinkFailure::as_str()</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> reason() {
        return reason.asOptional();
    }

    /**
     * The {@code revision} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> revision() {
        return revision.asOptional();
    }

    /**
     * The {@code uplink} property.
     *
     * @return the value, never null
     */
    public String uplink() {
        return Utils.required(uplink, "uplink");
    }

    /**
     * The {@code uplink_uid} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> uplinkUid() {
        return uplinkUid.asOptional();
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
        PlatformUplinkEventLog that = (PlatformUplinkEventLog) o;
        return Objects.equals(action, that.action)
                && Objects.equals(actor, that.actor)
                && Objects.equals(actorEmail, that.actorEmail)
                && Objects.equals(actorKind, that.actorKind)
                && Objects.equals(closeCode, that.closeCode)
                && Objects.equals(dataClass, that.dataClass)
                && Objects.equals(dataClasses, that.dataClasses)
                && Objects.equals(day, that.day)
                && Objects.equals(endpointHost, that.endpointHost)
                && Objects.equals(generation, that.generation)
                && Objects.equals(keyId, that.keyId)
                && Objects.equals(lineCount, that.lineCount)
                && Objects.equals(organizationCount, that.organizationCount)
                && Objects.equals(organizationScope, that.organizationScope)
                && Objects.equals(partCount, that.partCount)
                && Objects.equals(reason, that.reason)
                && Objects.equals(revision, that.revision)
                && Objects.equals(uplink, that.uplink)
                && Objects.equals(uplinkUid, that.uplinkUid)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                action,
                actor,
                actorEmail,
                actorKind,
                closeCode,
                dataClass,
                dataClasses,
                day,
                endpointHost,
                generation,
                keyId,
                lineCount,
                organizationCount,
                organizationScope,
                partCount,
                reason,
                revision,
                uplink,
                uplinkUid,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "PlatformUplinkEventLog{"
                + "action="
                + action
                + ", actor="
                + actor
                + ", actorEmail="
                + actorEmail
                + ", actorKind="
                + actorKind
                + ", closeCode="
                + closeCode
                + ", dataClass="
                + dataClass
                + ", dataClasses="
                + dataClasses
                + ", day="
                + day
                + ", endpointHost="
                + endpointHost
                + ", generation="
                + generation
                + ", keyId="
                + keyId
                + ", lineCount="
                + lineCount
                + ", organizationCount="
                + organizationCount
                + ", organizationScope="
                + organizationScope
                + ", partCount="
                + partCount
                + ", reason="
                + reason
                + ", revision="
                + revision
                + ", uplink="
                + uplink
                + ", uplinkUid="
                + uplinkUid
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PlatformUplinkEventLog}. */
    public static final class Builder {
        private PlatformUplinkAction action;
        private String actor;
        private JsonField<String> actorEmail = JsonField.missing();
        private PlatformUplinkActorKind actorKind;
        private JsonField<Integer> closeCode = JsonField.missing();
        private JsonField<String> dataClass = JsonField.missing();
        private List<String> dataClasses;
        private JsonField<LocalDate> day = JsonField.missing();
        private JsonField<String> endpointHost = JsonField.missing();
        private JsonField<Long> generation = JsonField.missing();
        private JsonField<String> keyId = JsonField.missing();
        private JsonField<Integer> lineCount = JsonField.missing();
        private JsonField<Integer> organizationCount = JsonField.missing();
        private JsonField<String> organizationScope = JsonField.missing();
        private JsonField<Integer> partCount = JsonField.missing();
        private JsonField<String> reason = JsonField.missing();
        private JsonField<Long> revision = JsonField.missing();
        private String uplink;
        private JsonField<String> uplinkUid = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code action} property.
         *
         * @param action the value
         * @return this builder
         */
        public Builder action(PlatformUplinkAction action) {
            this.action = action;
            return this;
        }

        /**
         * The platform admin's validated token subject (<code>sub</code>), or the uplink's
         * ServiceAccount username as the token review reported it.
         *
         * @param actor the value
         * @return this builder
         */
        public Builder actor(String actor) {
            this.actor = actor;
            return this;
        }

        /**
         * The platform admin's email when the token carries one: informational, the IdP lets the
         * user change it. Never set for an uplink or the console.
         *
         * @param actorEmail the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder actorEmail(String actorEmail) {
            this.actorEmail = JsonField.ofNullable(actorEmail);
            return this;
        }

        /**
         * The {@code actor_kind} property.
         *
         * @param actorKind the value
         * @return this builder
         */
        public Builder actorKind(PlatformUplinkActorKind actorKind) {
            this.actorKind = actorKind;
            return this;
        }

        /**
         * The {@code close_code} property.
         *
         * @param closeCode the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder closeCode(Integer closeCode) {
            this.closeCode = JsonField.ofNullable(closeCode);
            return this;
        }

        /**
         * The class of an <code>uplink_read</code> or <code>day_sent</code> record.
         *
         * @param dataClass the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder dataClass(String dataClass) {
            this.dataClass = JsonField.ofNullable(dataClass);
            return this;
        }

        /**
         * The {@code data_classes} property.
         *
         * @param dataClasses the value
         * @return this builder
         */
        public Builder dataClasses(List<String> dataClasses) {
            this.dataClasses = Utils.mutableList(dataClasses);
            return this;
        }

        /**
         * Adds an item to {@code data_classes}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addDataClassesItem(String item) {
            if (this.dataClasses == null) {
                this.dataClasses = new ArrayList<>();
            }
            this.dataClasses.add(item);
            return this;
        }

        /**
         * The {@code day} property.
         *
         * @param day the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder day(LocalDate day) {
            this.day = JsonField.ofNullable(day);
            return this;
        }

        /**
         * The {@code endpoint_host} property.
         *
         * @param endpointHost the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder endpointHost(String endpointHost) {
            this.endpointHost = JsonField.ofNullable(endpointHost);
            return this;
        }

        /**
         * The {@code generation} property.
         *
         * @param generation the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder generation(Long generation) {
            this.generation = JsonField.ofNullable(generation);
            return this;
        }

        /**
         * The {@code key_id} property.
         *
         * @param keyId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder keyId(String keyId) {
            this.keyId = JsonField.ofNullable(keyId);
            return this;
        }

        /**
         * The {@code line_count} property.
         *
         * @param lineCount the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lineCount(Integer lineCount) {
            this.lineCount = JsonField.ofNullable(lineCount);
            return this;
        }

        /**
         * The {@code organization_count} property.
         *
         * @param organizationCount the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder organizationCount(Integer organizationCount) {
            this.organizationCount = JsonField.ofNullable(organizationCount);
            return this;
        }

        /**
         * The {@code organization_scope} property.
         *
         * @param organizationScope the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder organizationScope(String organizationScope) {
            this.organizationScope = JsonField.ofNullable(organizationScope);
            return this;
        }

        /**
         * The {@code part_count} property.
         *
         * @param partCount the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder partCount(Integer partCount) {
            this.partCount = JsonField.ofNullable(partCount);
            return this;
        }

        /**
         * <code>UplinkFailure::as_str()</code>.
         *
         * @param reason the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder reason(String reason) {
            this.reason = JsonField.ofNullable(reason);
            return this;
        }

        /**
         * The {@code revision} property.
         *
         * @param revision the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder revision(Long revision) {
            this.revision = JsonField.ofNullable(revision);
            return this;
        }

        /**
         * The {@code uplink} property.
         *
         * @param uplink the value
         * @return this builder
         */
        public Builder uplink(String uplink) {
            this.uplink = uplink;
            return this;
        }

        /**
         * The {@code uplink_uid} property.
         *
         * @param uplinkUid the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder uplinkUid(String uplinkUid) {
            this.uplinkUid = JsonField.ofNullable(uplinkUid);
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
         * The {@code PlatformUplinkEventLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PlatformUplinkEventLog build() {
            Utils.checkRequired(action, "action");
            Utils.checkRequired(actor, "actor");
            Utils.checkRequired(actorKind, "actor_kind");
            Utils.checkRequired(uplink, "uplink");
            return new PlatformUplinkEventLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code PlatformUplinkEventLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PlatformUplinkEventLog fromJson(String json) {
        return Utils.parse(json, PlatformUplinkEventLog.class);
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
