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
 * One Falco detection, after redaction, dedup and attribution — the shape actually persisted.
 * Fields Falco's <code>output_fields</code> may omit (rule dependent — see falcosidekick's own
 * docs) are <code>Option</code>; forcing them non-optional would make ingestion brittle to Falco's
 * own rule authoring.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RuntimeSecurityAlertLog {
    @JsonProperty("container_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> containerId = JsonField.missing();

    @JsonProperty("container_image")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> containerImage = JsonField.missing();

    @JsonProperty("falco_uuid")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> falcoUuid = JsonField.missing();

    @JsonProperty("first_seen")
    private OffsetDateTime firstSeen;

    @JsonProperty("harbor_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> harborId = JsonField.missing();

    @JsonProperty("is_platform_namespace")
    private Boolean isPlatformNamespace;

    @JsonProperty("last_seen")
    private OffsetDateTime lastSeen;

    @JsonProperty("namespace")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> namespace = JsonField.missing();

    @JsonProperty("node")
    private String node;

    @JsonProperty("occurrences")
    private Integer occurrences;

    @JsonProperty("output")
    private String output;

    @JsonProperty("pod")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> pod = JsonField.missing();

    @JsonProperty("priority")
    private RuntimeAlertPriority priority;

    @JsonProperty("process")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> process = JsonField.missing();

    @JsonProperty("process_cmdline")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> processCmdline = JsonField.missing();

    @JsonProperty("rule")
    private String rule;

    @JsonProperty("source")
    private String source;

    @JsonProperty("tags")
    private List<String> tags;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RuntimeSecurityAlertLog() {}

    private RuntimeSecurityAlertLog(Builder builder) {
        this.containerId = builder.containerId;
        this.containerImage = builder.containerImage;
        this.falcoUuid = builder.falcoUuid;
        this.firstSeen = builder.firstSeen;
        this.harborId = builder.harborId;
        this.isPlatformNamespace = builder.isPlatformNamespace;
        this.lastSeen = builder.lastSeen;
        this.namespace = builder.namespace;
        this.node = builder.node;
        this.occurrences = builder.occurrences;
        this.output = builder.output;
        this.pod = builder.pod;
        this.priority = builder.priority;
        this.process = builder.process;
        this.processCmdline = builder.processCmdline;
        this.rule = builder.rule;
        this.source = builder.source;
        this.tags = Utils.copyList(builder.tags);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RuntimeSecurityAlertLog}.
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
        builder.containerId = containerId;
        builder.containerImage = containerImage;
        builder.falcoUuid = falcoUuid;
        builder.firstSeen = firstSeen;
        builder.harborId = harborId;
        builder.isPlatformNamespace = isPlatformNamespace;
        builder.lastSeen = lastSeen;
        builder.namespace = namespace;
        builder.node = node;
        builder.occurrences = occurrences;
        builder.output = output;
        builder.pod = pod;
        builder.priority = priority;
        builder.process = process;
        builder.processCmdline = processCmdline;
        builder.rule = rule;
        builder.source = source;
        builder.tags = Utils.mutableList(tags);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code container_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> containerId() {
        return containerId.asOptional();
    }

    /**
     * The {@code container_image} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> containerImage() {
        return containerImage.asOptional();
    }

    /**
     * The {@code falco_uuid} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> falcoUuid() {
        return falcoUuid.asOptional();
    }

    /**
     * The {@code first_seen} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime firstSeen() {
        return Utils.required(firstSeen, "first_seen");
    }

    /**
     * The {@code harbor_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> harborId() {
        return harborId.asOptional();
    }

    /**
     * <code>true</code> when the namespace resolver (D3) placed this alert in a platform namespace
     * rather than a tenant one — distinct from unattributed (no organization AND <code>
     * is_platform_namespace == false</code>).
     *
     * @return the value, never null
     */
    public Boolean isPlatformNamespace() {
        return Utils.required(isPlatformNamespace, "is_platform_namespace");
    }

    /**
     * The {@code last_seen} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime lastSeen() {
        return Utils.required(lastSeen, "last_seen");
    }

    /**
     * The {@code namespace} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> namespace() {
        return namespace.asOptional();
    }

    /**
     * The {@code node} property.
     *
     * @return the value, never null
     */
    public String node() {
        return Utils.required(node, "node");
    }

    /**
     * Repeats collapsed by the ingestion dedup window (D4). <code>1</code> when unique.
     *
     * @return the value, never null
     */
    public Integer occurrences() {
        return Utils.required(occurrences, "occurrences");
    }

    /**
     * Falco's rendered message, **after the D4 scrubber** — never verbatim.
     *
     * @return the value, never null
     */
    public String output() {
        return Utils.required(output, "output");
    }

    /**
     * The {@code pod} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> pod() {
        return pod.asOptional();
    }

    /**
     * The {@code priority} property.
     *
     * @return the value, never null
     */
    public RuntimeAlertPriority priority() {
        return Utils.required(priority, "priority");
    }

    /**
     * The {@code process} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> process() {
        return process.asOptional();
    }

    /**
     * Scrubbed and length-capped before storage — see <code>runtime_security::redact</code>. Never
     * verbatim.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> processCmdline() {
        return processCmdline.asOptional();
    }

    /**
     * The {@code rule} property.
     *
     * @return the value, never null
     */
    public String rule() {
        return Utils.required(rule, "rule");
    }

    /**
     * <code>"syscall"</code> today; <code>"k8s_audit"</code> once that plugin lands (phase 2).
     *
     * @return the value, never null
     */
    public String source() {
        return Utils.required(source, "source");
    }

    /**
     * The {@code tags} property.
     *
     * @return the value, never null
     */
    public List<String> tags() {
        return Utils.required(tags, "tags");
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
        RuntimeSecurityAlertLog that = (RuntimeSecurityAlertLog) o;
        return Objects.equals(containerId, that.containerId)
                && Objects.equals(containerImage, that.containerImage)
                && Objects.equals(falcoUuid, that.falcoUuid)
                && Objects.equals(firstSeen, that.firstSeen)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(isPlatformNamespace, that.isPlatformNamespace)
                && Objects.equals(lastSeen, that.lastSeen)
                && Objects.equals(namespace, that.namespace)
                && Objects.equals(node, that.node)
                && Objects.equals(occurrences, that.occurrences)
                && Objects.equals(output, that.output)
                && Objects.equals(pod, that.pod)
                && Objects.equals(priority, that.priority)
                && Objects.equals(process, that.process)
                && Objects.equals(processCmdline, that.processCmdline)
                && Objects.equals(rule, that.rule)
                && Objects.equals(source, that.source)
                && Objects.equals(tags, that.tags)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                containerId,
                containerImage,
                falcoUuid,
                firstSeen,
                harborId,
                isPlatformNamespace,
                lastSeen,
                namespace,
                node,
                occurrences,
                output,
                pod,
                priority,
                process,
                processCmdline,
                rule,
                source,
                tags,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "RuntimeSecurityAlertLog{"
                + "containerId="
                + containerId
                + ", containerImage="
                + containerImage
                + ", falcoUuid="
                + falcoUuid
                + ", firstSeen="
                + firstSeen
                + ", harborId="
                + harborId
                + ", isPlatformNamespace="
                + isPlatformNamespace
                + ", lastSeen="
                + lastSeen
                + ", namespace="
                + namespace
                + ", node="
                + node
                + ", occurrences="
                + occurrences
                + ", output="
                + output
                + ", pod="
                + pod
                + ", priority="
                + priority
                + ", process="
                + process
                + ", processCmdline="
                + processCmdline
                + ", rule="
                + rule
                + ", source="
                + source
                + ", tags="
                + tags
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RuntimeSecurityAlertLog}. */
    public static final class Builder {
        private JsonField<String> containerId = JsonField.missing();
        private JsonField<String> containerImage = JsonField.missing();
        private JsonField<String> falcoUuid = JsonField.missing();
        private OffsetDateTime firstSeen;
        private JsonField<UUID> harborId = JsonField.missing();
        private Boolean isPlatformNamespace;
        private OffsetDateTime lastSeen;
        private JsonField<String> namespace = JsonField.missing();
        private String node;
        private Integer occurrences;
        private String output;
        private JsonField<String> pod = JsonField.missing();
        private RuntimeAlertPriority priority;
        private JsonField<String> process = JsonField.missing();
        private JsonField<String> processCmdline = JsonField.missing();
        private String rule;
        private String source;
        private List<String> tags;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code container_id} property.
         *
         * @param containerId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder containerId(String containerId) {
            this.containerId = JsonField.ofNullable(containerId);
            return this;
        }

        /**
         * The {@code container_image} property.
         *
         * @param containerImage the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder containerImage(String containerImage) {
            this.containerImage = JsonField.ofNullable(containerImage);
            return this;
        }

        /**
         * The {@code falco_uuid} property.
         *
         * @param falcoUuid the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder falcoUuid(String falcoUuid) {
            this.falcoUuid = JsonField.ofNullable(falcoUuid);
            return this;
        }

        /**
         * The {@code first_seen} property.
         *
         * @param firstSeen the value
         * @return this builder
         */
        public Builder firstSeen(OffsetDateTime firstSeen) {
            this.firstSeen = firstSeen;
            return this;
        }

        /**
         * The {@code harbor_id} property.
         *
         * @param harborId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder harborId(UUID harborId) {
            this.harborId = JsonField.ofNullable(harborId);
            return this;
        }

        /**
         * <code>true</code> when the namespace resolver (D3) placed this alert in a platform
         * namespace rather than a tenant one — distinct from unattributed (no organization AND
         * <code>is_platform_namespace == false</code>).
         *
         * @param isPlatformNamespace the value
         * @return this builder
         */
        public Builder isPlatformNamespace(Boolean isPlatformNamespace) {
            this.isPlatformNamespace = isPlatformNamespace;
            return this;
        }

        /**
         * The {@code last_seen} property.
         *
         * @param lastSeen the value
         * @return this builder
         */
        public Builder lastSeen(OffsetDateTime lastSeen) {
            this.lastSeen = lastSeen;
            return this;
        }

        /**
         * The {@code namespace} property.
         *
         * @param namespace the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder namespace(String namespace) {
            this.namespace = JsonField.ofNullable(namespace);
            return this;
        }

        /**
         * The {@code node} property.
         *
         * @param node the value
         * @return this builder
         */
        public Builder node(String node) {
            this.node = node;
            return this;
        }

        /**
         * Repeats collapsed by the ingestion dedup window (D4). <code>1</code> when unique.
         *
         * @param occurrences the value
         * @return this builder
         */
        public Builder occurrences(Integer occurrences) {
            this.occurrences = occurrences;
            return this;
        }

        /**
         * Falco's rendered message, **after the D4 scrubber** — never verbatim.
         *
         * @param output the value
         * @return this builder
         */
        public Builder output(String output) {
            this.output = output;
            return this;
        }

        /**
         * The {@code pod} property.
         *
         * @param pod the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder pod(String pod) {
            this.pod = JsonField.ofNullable(pod);
            return this;
        }

        /**
         * The {@code priority} property.
         *
         * @param priority the value
         * @return this builder
         */
        public Builder priority(RuntimeAlertPriority priority) {
            this.priority = priority;
            return this;
        }

        /**
         * The {@code process} property.
         *
         * @param process the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder process(String process) {
            this.process = JsonField.ofNullable(process);
            return this;
        }

        /**
         * Scrubbed and length-capped before storage — see <code>runtime_security::redact</code>.
         * Never verbatim.
         *
         * @param processCmdline the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder processCmdline(String processCmdline) {
            this.processCmdline = JsonField.ofNullable(processCmdline);
            return this;
        }

        /**
         * The {@code rule} property.
         *
         * @param rule the value
         * @return this builder
         */
        public Builder rule(String rule) {
            this.rule = rule;
            return this;
        }

        /**
         * <code>"syscall"</code> today; <code>"k8s_audit"</code> once that plugin lands (phase 2).
         *
         * @param source the value
         * @return this builder
         */
        public Builder source(String source) {
            this.source = source;
            return this;
        }

        /**
         * The {@code tags} property.
         *
         * @param tags the value
         * @return this builder
         */
        public Builder tags(List<String> tags) {
            this.tags = Utils.mutableList(tags);
            return this;
        }

        /**
         * Adds an item to {@code tags}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addTagsItem(String item) {
            if (this.tags == null) {
                this.tags = new ArrayList<>();
            }
            this.tags.add(item);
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
         * The {@code RuntimeSecurityAlertLog}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RuntimeSecurityAlertLog build() {
            Utils.checkRequired(firstSeen, "first_seen");
            Utils.checkRequired(isPlatformNamespace, "is_platform_namespace");
            Utils.checkRequired(lastSeen, "last_seen");
            Utils.checkRequired(node, "node");
            Utils.checkRequired(occurrences, "occurrences");
            Utils.checkRequired(output, "output");
            Utils.checkRequired(priority, "priority");
            Utils.checkRequired(rule, "rule");
            Utils.checkRequired(source, "source");
            Utils.checkRequired(tags, "tags");
            return new RuntimeSecurityAlertLog(this);
        }
    }

    /**
     * Parse {@code json} as {@code RuntimeSecurityAlertLog}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static RuntimeSecurityAlertLog fromJson(String json) {
        return Utils.parse(json, RuntimeSecurityAlertLog.class);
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
