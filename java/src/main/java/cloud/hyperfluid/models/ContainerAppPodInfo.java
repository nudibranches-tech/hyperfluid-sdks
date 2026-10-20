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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ContainerAppPodInfo {
    @JsonProperty("blocking_container")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> blockingContainer = JsonField.missing();

    @JsonProperty("containers")
    private List<String> containers;

    @JsonProperty("image")
    private String image;

    @JsonProperty("image_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> imageId = JsonField.missing();

    @JsonProperty("name")
    private String name;

    @JsonProperty("phase")
    private String phase;

    @JsonProperty("ready")
    private Boolean ready;

    @JsonProperty("restarts")
    private Integer restarts;

    @JsonProperty("started_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> startedAt = JsonField.missing();

    @JsonProperty("starting")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> starting = JsonField.missing();

    @JsonProperty("status_message")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> statusMessage = JsonField.missing();

    @JsonProperty("status_reason")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> statusReason = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ContainerAppPodInfo() {}

    private ContainerAppPodInfo(Builder builder) {
        this.blockingContainer = builder.blockingContainer;
        this.containers = Utils.copyList(builder.containers);
        this.image = builder.image;
        this.imageId = builder.imageId;
        this.name = builder.name;
        this.phase = builder.phase;
        this.ready = builder.ready;
        this.restarts = builder.restarts;
        this.startedAt = builder.startedAt;
        this.starting = builder.starting;
        this.statusMessage = builder.statusMessage;
        this.statusReason = builder.statusReason;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ContainerAppPodInfo}.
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
        builder.blockingContainer = blockingContainer;
        builder.containers = Utils.mutableList(containers);
        builder.image = image;
        builder.imageId = imageId;
        builder.name = name;
        builder.phase = phase;
        builder.ready = ready;
        builder.restarts = restarts;
        builder.startedAt = startedAt;
        builder.starting = starting;
        builder.statusMessage = statusMessage;
        builder.statusReason = statusReason;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Name of the container <code>status_reason</code>/<code>status_message</code> describe, when
     * it names an init container specifically (e.g. <code>Init:0/1</code> surfaces as "blocked on
     * init container <code>bootstrap-oidc</code>" rather than a bare phase). <code>None</code> when
     * the app has no init containers, every init container has already completed, or the pod is
     * ready.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> blockingContainer() {
        return blockingContainer.asOptional();
    }

    /**
     * Every container this pod actually has, app container first then init containers in declared
     * order (<code>pod_container_names</code>). The log-picker UI builds its options from here, not
     * from the CRD's current spec, so an older or newer pod mid-rollout only ever offers containers
     * it really has.
     *
     * @return the value, never null
     */
    public List<String> containers() {
        return Utils.required(containers, "containers");
    }

    /**
     * The main container's image reference as Kubernetes resolved it. May still be a tag rather
     * than a digest. Empty until the container has reported a status.
     *
     * @return the value, never null
     */
    public String image() {
        return Utils.required(image, "image");
    }

    /**
     * The digest this pod is actually running (<code>sha256:...</code>), read from the main
     * container's live status. Absent while the container is still being created or pulled, or if
     * the reported value carries no digest at all.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> imageId() {
        return imageId.asOptional();
    }

    /**
     * The {@code name} property.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * The {@code phase} property.
     *
     * @return the value, never null
     */
    public String phase() {
        return Utils.required(phase, "phase");
    }

    /**
     * The {@code ready} property.
     *
     * @return the value, never null
     */
    public Boolean ready() {
        return Utils.required(ready, "ready");
    }

    /**
     * The {@code restarts} property.
     *
     * @return the value, never null
     */
    public Integer restarts() {
        return Utils.required(restarts, "restarts");
    }

    /**
     * The {@code started_at} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> startedAt() {
        return startedAt.asOptional();
    }

    /**
     * True = still starting up (no readiness verdict yet, e.g. ContainerCreating /
     * PodInitializing); False = container running but probe actively failing / unready; None when
     * <code>ready == true</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> starting() {
        return starting.asOptional();
    }

    /**
     * Longer human-readable explanation (waiting.message / prior-termination detail /
     * Ready-condition message). None when <code>ready == true</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> statusMessage() {
        return statusMessage.asOptional();
    }

    /**
     * Short, machine-ish reason a non-ready instance is unhealthy, e.g. "ContainerCreating",
     * "CrashLoopBackOff", "ImagePullBackOff", "ContainersNotReady". None when <code>ready == true
     * </code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> statusReason() {
        return statusReason.asOptional();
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
        ContainerAppPodInfo that = (ContainerAppPodInfo) o;
        return Objects.equals(blockingContainer, that.blockingContainer)
                && Objects.equals(containers, that.containers)
                && Objects.equals(image, that.image)
                && Objects.equals(imageId, that.imageId)
                && Objects.equals(name, that.name)
                && Objects.equals(phase, that.phase)
                && Objects.equals(ready, that.ready)
                && Objects.equals(restarts, that.restarts)
                && Objects.equals(startedAt, that.startedAt)
                && Objects.equals(starting, that.starting)
                && Objects.equals(statusMessage, that.statusMessage)
                && Objects.equals(statusReason, that.statusReason)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                blockingContainer,
                containers,
                image,
                imageId,
                name,
                phase,
                ready,
                restarts,
                startedAt,
                starting,
                statusMessage,
                statusReason,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ContainerAppPodInfo{"
                + "blockingContainer="
                + blockingContainer
                + ", containers="
                + containers
                + ", image="
                + image
                + ", imageId="
                + imageId
                + ", name="
                + name
                + ", phase="
                + phase
                + ", ready="
                + ready
                + ", restarts="
                + restarts
                + ", startedAt="
                + startedAt
                + ", starting="
                + starting
                + ", statusMessage="
                + statusMessage
                + ", statusReason="
                + statusReason
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ContainerAppPodInfo}. */
    public static final class Builder {
        private JsonField<String> blockingContainer = JsonField.missing();
        private List<String> containers;
        private String image;
        private JsonField<String> imageId = JsonField.missing();
        private String name;
        private String phase;
        private Boolean ready;
        private Integer restarts;
        private JsonField<String> startedAt = JsonField.missing();
        private JsonField<Boolean> starting = JsonField.missing();
        private JsonField<String> statusMessage = JsonField.missing();
        private JsonField<String> statusReason = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Name of the container <code>status_reason</code>/<code>status_message</code> describe,
         * when it names an init container specifically (e.g. <code>Init:0/1</code> surfaces as
         * "blocked on init container <code>bootstrap-oidc</code>" rather than a bare phase). <code>
         * None</code> when the app has no init containers, every init container has already
         * completed, or the pod is ready.
         *
         * @param blockingContainer the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder blockingContainer(String blockingContainer) {
            this.blockingContainer = JsonField.ofNullable(blockingContainer);
            return this;
        }

        /**
         * Every container this pod actually has, app container first then init containers in
         * declared order (<code>pod_container_names</code>). The log-picker UI builds its options
         * from here, not from the CRD's current spec, so an older or newer pod mid-rollout only
         * ever offers containers it really has.
         *
         * @param containers the value
         * @return this builder
         */
        public Builder containers(List<String> containers) {
            this.containers = Utils.mutableList(containers);
            return this;
        }

        /**
         * Adds an item to {@code containers}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addContainersItem(String item) {
            if (this.containers == null) {
                this.containers = new ArrayList<>();
            }
            this.containers.add(item);
            return this;
        }

        /**
         * The main container's image reference as Kubernetes resolved it. May still be a tag rather
         * than a digest. Empty until the container has reported a status.
         *
         * @param image the value
         * @return this builder
         */
        public Builder image(String image) {
            this.image = image;
            return this;
        }

        /**
         * The digest this pod is actually running (<code>sha256:...</code>), read from the main
         * container's live status. Absent while the container is still being created or pulled, or
         * if the reported value carries no digest at all.
         *
         * @param imageId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder imageId(String imageId) {
            this.imageId = JsonField.ofNullable(imageId);
            return this;
        }

        /**
         * The {@code name} property.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * The {@code phase} property.
         *
         * @param phase the value
         * @return this builder
         */
        public Builder phase(String phase) {
            this.phase = phase;
            return this;
        }

        /**
         * The {@code ready} property.
         *
         * @param ready the value
         * @return this builder
         */
        public Builder ready(Boolean ready) {
            this.ready = ready;
            return this;
        }

        /**
         * The {@code restarts} property.
         *
         * @param restarts the value
         * @return this builder
         */
        public Builder restarts(Integer restarts) {
            this.restarts = restarts;
            return this;
        }

        /**
         * The {@code started_at} property.
         *
         * @param startedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder startedAt(String startedAt) {
            this.startedAt = JsonField.ofNullable(startedAt);
            return this;
        }

        /**
         * True = still starting up (no readiness verdict yet, e.g. ContainerCreating /
         * PodInitializing); False = container running but probe actively failing / unready; None
         * when <code>ready == true</code>.
         *
         * @param starting the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder starting(Boolean starting) {
            this.starting = JsonField.ofNullable(starting);
            return this;
        }

        /**
         * Longer human-readable explanation (waiting.message / prior-termination detail /
         * Ready-condition message). None when <code>ready == true</code>.
         *
         * @param statusMessage the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder statusMessage(String statusMessage) {
            this.statusMessage = JsonField.ofNullable(statusMessage);
            return this;
        }

        /**
         * Short, machine-ish reason a non-ready instance is unhealthy, e.g. "ContainerCreating",
         * "CrashLoopBackOff", "ImagePullBackOff", "ContainersNotReady". None when <code>
         * ready == true</code>.
         *
         * @param statusReason the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder statusReason(String statusReason) {
            this.statusReason = JsonField.ofNullable(statusReason);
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
         * The {@code ContainerAppPodInfo}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ContainerAppPodInfo build() {
            Utils.checkRequired(containers, "containers");
            Utils.checkRequired(image, "image");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(phase, "phase");
            Utils.checkRequired(ready, "ready");
            Utils.checkRequired(restarts, "restarts");
            return new ContainerAppPodInfo(this);
        }
    }

    /**
     * Parse {@code json} as {@code ContainerAppPodInfo}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ContainerAppPodInfo fromJson(String json) {
        return Utils.parse(json, ContainerAppPodInfo.class);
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
