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

/**
 * Partial update. Only present fields are applied. Empty strings clear <code>description</code> /
 * <code>context</code> / <code>inference.model</code>.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class UpdateAiAgentRequest {
    @JsonProperty("allow_platform_tools")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> allowPlatformTools = JsonField.missing();

    @JsonProperty("budgets")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<AiAgentBudgetsDto> budgets = JsonField.missing();

    @JsonProperty("context")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> context = JsonField.missing();

    @JsonProperty("data_sources")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<AiAgentDataSourceDto>> dataSources = JsonField.missing();

    @JsonProperty("decisions")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<AiAgentDecisionsDto> decisions = JsonField.missing();

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("desired_state")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<AiAgentDesiredStateDto> desiredState = JsonField.missing();

    @JsonProperty("detach_service_account")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> detachServiceAccount = JsonField.missing();

    @JsonProperty("egress")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<WorkloadEgress> egress = JsonField.missing();

    @JsonProperty("inference")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<AiAgentInferenceDto> inference = JsonField.missing();

    @JsonProperty("interfaces")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<String>> interfaces = JsonField.missing();

    @JsonProperty("mail")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<AiAgentMailDto> mail = JsonField.missing();

    @JsonProperty("mission")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> mission = JsonField.missing();

    @JsonProperty("question_set")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<String>> questionSet = JsonField.missing();

    @JsonProperty("service_account_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> serviceAccountId = JsonField.missing();

    @JsonProperty("speciality")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> speciality = JsonField.missing();

    @JsonProperty("subagent_of")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> subagentOf = JsonField.missing();

    @JsonProperty("system_prompt")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> systemPrompt = JsonField.missing();

    @JsonProperty("tools")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<String>> tools = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UpdateAiAgentRequest() {}

    private UpdateAiAgentRequest(Builder builder) {
        this.allowPlatformTools = builder.allowPlatformTools;
        this.budgets = builder.budgets;
        this.context = builder.context;
        this.dataSources = builder.dataSources.map(Utils::copyList);
        this.decisions = builder.decisions;
        this.description = builder.description;
        this.desiredState = builder.desiredState;
        this.detachServiceAccount = builder.detachServiceAccount;
        this.egress = builder.egress;
        this.inference = builder.inference;
        this.interfaces = builder.interfaces.map(Utils::copyList);
        this.mail = builder.mail;
        this.mission = builder.mission;
        this.questionSet = builder.questionSet.map(Utils::copyList);
        this.serviceAccountId = builder.serviceAccountId;
        this.speciality = builder.speciality;
        this.subagentOf = builder.subagentOf;
        this.systemPrompt = builder.systemPrompt;
        this.tools = builder.tools.map(Utils::copyList);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UpdateAiAgentRequest}.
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
        builder.allowPlatformTools = allowPlatformTools;
        builder.budgets = budgets;
        builder.context = context;
        builder.dataSources = dataSources.map(Utils::mutableList);
        builder.decisions = decisions;
        builder.description = description;
        builder.desiredState = desiredState;
        builder.detachServiceAccount = detachServiceAccount;
        builder.egress = egress;
        builder.inference = inference;
        builder.interfaces = interfaces.map(Utils::mutableList);
        builder.mail = mail;
        builder.mission = mission;
        builder.questionSet = questionSet.map(Utils::mutableList);
        builder.serviceAccountId = serviceAccountId;
        builder.speciality = speciality;
        builder.subagentOf = subagentOf;
        builder.systemPrompt = systemPrompt;
        builder.tools = tools.map(Utils::mutableList);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Let the chat channels (Matrix, Slack, Discord) drive this agent although its tools include
     * general <code>hfctl</code> (or every tool), i.e. the organization's service account. <code>
     * false</code> removes the override; a channel that needs it is then refused.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> allowPlatformTools() {
        return allowPlatformTools.asOptional();
    }

    /**
     * The {@code budgets} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<AiAgentBudgetsDto> budgets() {
        return budgets.asOptional();
    }

    /**
     * The {@code context} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> context() {
        return context.asOptional();
    }

    /**
     * The {@code data_sources} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<AiAgentDataSourceDto>> dataSources() {
        return dataSources.asOptional();
    }

    /**
     * The {@code decisions} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<AiAgentDecisionsDto> decisions() {
        return decisions.asOptional();
    }

    /**
     * The {@code description} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> description() {
        return description.asOptional();
    }

    /**
     * The {@code desired_state} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<AiAgentDesiredStateDto> desiredState() {
        return desiredState.asOptional();
    }

    /**
     * True detaches the current service account.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> detachServiceAccount() {
        return detachServiceAccount.asOptional();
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
     * The {@code inference} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<AiAgentInferenceDto> inference() {
        return inference.asOptional();
    }

    /**
     * The {@code interfaces} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<String>> interfaces() {
        return interfaces.asOptional();
    }

    /**
     * The {@code mail} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<AiAgentMailDto> mail() {
        return mail.asOptional();
    }

    /**
     * Replaces this capability's own instructions. An empty string clears them.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> mission() {
        return mission.asOptional();
    }

    /**
     * The {@code question_set} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<String>> questionSet() {
        return questionSet.asOptional();
    }

    /**
     * Attach this service account. Ignored when <code>detach_service_account</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> serviceAccountId() {
        return serviceAccountId.asOptional();
    }

    /**
     * Replaces the speciality. An empty string clears it.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> speciality() {
        return speciality.asOptional();
    }

    /**
     * Replaces the owning router. An empty string detaches the subagent.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> subagentOf() {
        return subagentOf.asOptional();
    }

    /**
     * The {@code system_prompt} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> systemPrompt() {
        return systemPrompt.asOptional();
    }

    /**
     * Replaces the tool list. An empty array restores every tool and command.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<String>> tools() {
        return tools.asOptional();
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
        UpdateAiAgentRequest that = (UpdateAiAgentRequest) o;
        return Objects.equals(allowPlatformTools, that.allowPlatformTools)
                && Objects.equals(budgets, that.budgets)
                && Objects.equals(context, that.context)
                && Objects.equals(dataSources, that.dataSources)
                && Objects.equals(decisions, that.decisions)
                && Objects.equals(description, that.description)
                && Objects.equals(desiredState, that.desiredState)
                && Objects.equals(detachServiceAccount, that.detachServiceAccount)
                && Objects.equals(egress, that.egress)
                && Objects.equals(inference, that.inference)
                && Objects.equals(interfaces, that.interfaces)
                && Objects.equals(mail, that.mail)
                && Objects.equals(mission, that.mission)
                && Objects.equals(questionSet, that.questionSet)
                && Objects.equals(serviceAccountId, that.serviceAccountId)
                && Objects.equals(speciality, that.speciality)
                && Objects.equals(subagentOf, that.subagentOf)
                && Objects.equals(systemPrompt, that.systemPrompt)
                && Objects.equals(tools, that.tools)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                allowPlatformTools,
                budgets,
                context,
                dataSources,
                decisions,
                description,
                desiredState,
                detachServiceAccount,
                egress,
                inference,
                interfaces,
                mail,
                mission,
                questionSet,
                serviceAccountId,
                speciality,
                subagentOf,
                systemPrompt,
                tools,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "UpdateAiAgentRequest{"
                + "allowPlatformTools="
                + allowPlatformTools
                + ", budgets="
                + budgets
                + ", context="
                + context
                + ", dataSources="
                + dataSources
                + ", decisions="
                + decisions
                + ", description="
                + description
                + ", desiredState="
                + desiredState
                + ", detachServiceAccount="
                + detachServiceAccount
                + ", egress="
                + egress
                + ", inference="
                + inference
                + ", interfaces="
                + interfaces
                + ", mail="
                + mail
                + ", mission="
                + mission
                + ", questionSet="
                + questionSet
                + ", serviceAccountId="
                + serviceAccountId
                + ", speciality="
                + speciality
                + ", subagentOf="
                + subagentOf
                + ", systemPrompt="
                + systemPrompt
                + ", tools="
                + tools
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link UpdateAiAgentRequest}. */
    public static final class Builder {
        private JsonField<Boolean> allowPlatformTools = JsonField.missing();
        private JsonField<AiAgentBudgetsDto> budgets = JsonField.missing();
        private JsonField<String> context = JsonField.missing();
        private JsonField<List<AiAgentDataSourceDto>> dataSources = JsonField.missing();
        private JsonField<AiAgentDecisionsDto> decisions = JsonField.missing();
        private JsonField<String> description = JsonField.missing();
        private JsonField<AiAgentDesiredStateDto> desiredState = JsonField.missing();
        private JsonField<Boolean> detachServiceAccount = JsonField.missing();
        private JsonField<WorkloadEgress> egress = JsonField.missing();
        private JsonField<AiAgentInferenceDto> inference = JsonField.missing();
        private JsonField<List<String>> interfaces = JsonField.missing();
        private JsonField<AiAgentMailDto> mail = JsonField.missing();
        private JsonField<String> mission = JsonField.missing();
        private JsonField<List<String>> questionSet = JsonField.missing();
        private JsonField<UUID> serviceAccountId = JsonField.missing();
        private JsonField<String> speciality = JsonField.missing();
        private JsonField<String> subagentOf = JsonField.missing();
        private JsonField<String> systemPrompt = JsonField.missing();
        private JsonField<List<String>> tools = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Let the chat channels (Matrix, Slack, Discord) drive this agent although its tools
         * include general <code>hfctl</code> (or every tool), i.e. the organization's service
         * account. <code>false</code> removes the override; a channel that needs it is then
         * refused.
         *
         * @param allowPlatformTools the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder allowPlatformTools(Boolean allowPlatformTools) {
            this.allowPlatformTools = JsonField.ofNullable(allowPlatformTools);
            return this;
        }

        /**
         * The {@code budgets} property.
         *
         * @param budgets the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder budgets(AiAgentBudgetsDto budgets) {
            this.budgets = JsonField.ofNullable(budgets);
            return this;
        }

        /**
         * The {@code context} property.
         *
         * @param context the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder context(String context) {
            this.context = JsonField.ofNullable(context);
            return this;
        }

        /**
         * The {@code data_sources} property.
         *
         * @param dataSources the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder dataSources(List<AiAgentDataSourceDto> dataSources) {
            this.dataSources = JsonField.ofNullable(Utils.mutableList(dataSources));
            return this;
        }

        /**
         * Adds an item to {@code data_sources}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addDataSourcesItem(AiAgentDataSourceDto item) {
            List<AiAgentDataSourceDto> items = this.dataSources.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.dataSources = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * The {@code decisions} property.
         *
         * @param decisions the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder decisions(AiAgentDecisionsDto decisions) {
            this.decisions = JsonField.ofNullable(decisions);
            return this;
        }

        /**
         * The {@code description} property.
         *
         * @param description the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder description(String description) {
            this.description = JsonField.ofNullable(description);
            return this;
        }

        /**
         * The {@code desired_state} property.
         *
         * @param desiredState the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder desiredState(AiAgentDesiredStateDto desiredState) {
            this.desiredState = JsonField.ofNullable(desiredState);
            return this;
        }

        /**
         * True detaches the current service account.
         *
         * @param detachServiceAccount the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder detachServiceAccount(Boolean detachServiceAccount) {
            this.detachServiceAccount = JsonField.ofNullable(detachServiceAccount);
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
         * The {@code inference} property.
         *
         * @param inference the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder inference(AiAgentInferenceDto inference) {
            this.inference = JsonField.ofNullable(inference);
            return this;
        }

        /**
         * The {@code interfaces} property.
         *
         * @param interfaces the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder interfaces(List<String> interfaces) {
            this.interfaces = JsonField.ofNullable(Utils.mutableList(interfaces));
            return this;
        }

        /**
         * Adds an item to {@code interfaces}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addInterfacesItem(String item) {
            List<String> items = this.interfaces.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.interfaces = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * The {@code mail} property.
         *
         * @param mail the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder mail(AiAgentMailDto mail) {
            this.mail = JsonField.ofNullable(mail);
            return this;
        }

        /**
         * Replaces this capability's own instructions. An empty string clears them.
         *
         * @param mission the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder mission(String mission) {
            this.mission = JsonField.ofNullable(mission);
            return this;
        }

        /**
         * The {@code question_set} property.
         *
         * @param questionSet the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder questionSet(List<String> questionSet) {
            this.questionSet = JsonField.ofNullable(Utils.mutableList(questionSet));
            return this;
        }

        /**
         * Adds an item to {@code question_set}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addQuestionSetItem(String item) {
            List<String> items = this.questionSet.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.questionSet = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * Attach this service account. Ignored when <code>detach_service_account</code>.
         *
         * @param serviceAccountId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder serviceAccountId(UUID serviceAccountId) {
            this.serviceAccountId = JsonField.ofNullable(serviceAccountId);
            return this;
        }

        /**
         * Replaces the speciality. An empty string clears it.
         *
         * @param speciality the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder speciality(String speciality) {
            this.speciality = JsonField.ofNullable(speciality);
            return this;
        }

        /**
         * Replaces the owning router. An empty string detaches the subagent.
         *
         * @param subagentOf the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder subagentOf(String subagentOf) {
            this.subagentOf = JsonField.ofNullable(subagentOf);
            return this;
        }

        /**
         * The {@code system_prompt} property.
         *
         * @param systemPrompt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder systemPrompt(String systemPrompt) {
            this.systemPrompt = JsonField.ofNullable(systemPrompt);
            return this;
        }

        /**
         * Replaces the tool list. An empty array restores every tool and command.
         *
         * @param tools the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder tools(List<String> tools) {
            this.tools = JsonField.ofNullable(Utils.mutableList(tools));
            return this;
        }

        /**
         * Adds an item to {@code tools}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addToolsItem(String item) {
            List<String> items = this.tools.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.tools = JsonField.ofNullable(items);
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
         * The {@code UpdateAiAgentRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UpdateAiAgentRequest build() {
            return new UpdateAiAgentRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code UpdateAiAgentRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static UpdateAiAgentRequest fromJson(String json) {
        return Utils.parse(json, UpdateAiAgentRequest.class);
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
