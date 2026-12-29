// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Partial update. Only present fields are applied. Empty strings clear
/// <c>description</c> / <c>context</c> / <c>inference.model</c>.
/// </summary>
public sealed partial record UpdateAiAgentRequest
{
    /// <summary>
    /// Let the chat channels (Matrix, Slack, Discord) drive this agent although its
    /// tools include general <c>hfctl</c> (or every tool), i.e. the organization's
    /// service account. <c>false</c> removes the override; a channel that
    /// needs it is then refused.
    /// </summary>
    [JsonPropertyName("allow_platform_tools")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<bool?>))]
    public MaybeUnset<bool?> AllowPlatformTools { get; init; }

    /// <summary>The <c>budgets</c> property.</summary>
    [JsonPropertyName("budgets")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<AiAgentBudgetsDto?>))]
    public MaybeUnset<AiAgentBudgetsDto?> Budgets { get; init; }

    /// <summary>The <c>context</c> property.</summary>
    [JsonPropertyName("context")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<string?>))]
    public MaybeUnset<string?> Context { get; init; }

    /// <summary>The <c>data_sources</c> property.</summary>
    [JsonPropertyName("data_sources")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<IReadOnlyList<AiAgentDataSourceDto>?>))]
    public MaybeUnset<IReadOnlyList<AiAgentDataSourceDto>?> DataSources { get; init; }

    /// <summary>The <c>decisions</c> property.</summary>
    [JsonPropertyName("decisions")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<AiAgentDecisionsDto?>))]
    public MaybeUnset<AiAgentDecisionsDto?> Decisions { get; init; }

    /// <summary>The <c>description</c> property.</summary>
    [JsonPropertyName("description")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<string?>))]
    public MaybeUnset<string?> Description { get; init; }

    /// <summary>The <c>desired_state</c> property.</summary>
    [JsonPropertyName("desired_state")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<AiAgentDesiredStateDto?>))]
    public MaybeUnset<AiAgentDesiredStateDto?> DesiredState { get; init; }

    /// <summary>
    /// True detaches the current service account.
    /// </summary>
    [JsonPropertyName("detach_service_account")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<bool?>))]
    public MaybeUnset<bool?> DetachServiceAccount { get; init; }

    /// <summary>The <c>egress</c> property.</summary>
    [JsonPropertyName("egress")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<WorkloadEgress?>))]
    public MaybeUnset<WorkloadEgress?> Egress { get; init; }

    /// <summary>The <c>inference</c> property.</summary>
    [JsonPropertyName("inference")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<AiAgentInferenceDto?>))]
    public MaybeUnset<AiAgentInferenceDto?> Inference { get; init; }

    /// <summary>The <c>interfaces</c> property.</summary>
    [JsonPropertyName("interfaces")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<IReadOnlyList<string>?>))]
    public MaybeUnset<IReadOnlyList<string>?> Interfaces { get; init; }

    /// <summary>The <c>mail</c> property.</summary>
    [JsonPropertyName("mail")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<AiAgentMailDto?>))]
    public MaybeUnset<AiAgentMailDto?> Mail { get; init; }

    /// <summary>
    /// Replaces this capability's own instructions. An empty string clears them.
    /// </summary>
    [JsonPropertyName("mission")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<string?>))]
    public MaybeUnset<string?> Mission { get; init; }

    /// <summary>The <c>question_set</c> property.</summary>
    [JsonPropertyName("question_set")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<IReadOnlyList<string>?>))]
    public MaybeUnset<IReadOnlyList<string>?> QuestionSet { get; init; }

    /// <summary>
    /// Attach this service account. Ignored when <c>detach_service_account</c>.
    /// </summary>
    [JsonPropertyName("service_account_id")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<Guid?>))]
    public MaybeUnset<Guid?> ServiceAccountId { get; init; }

    /// <summary>
    /// Replaces the speciality. An empty string clears it.
    /// </summary>
    [JsonPropertyName("speciality")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<string?>))]
    public MaybeUnset<string?> Speciality { get; init; }

    /// <summary>
    /// Replaces the owning router. An empty string detaches the subagent.
    /// </summary>
    [JsonPropertyName("subagent_of")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<string?>))]
    public MaybeUnset<string?> SubagentOf { get; init; }

    /// <summary>The <c>system_prompt</c> property.</summary>
    [JsonPropertyName("system_prompt")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<string?>))]
    public MaybeUnset<string?> SystemPrompt { get; init; }

    /// <summary>
    /// Replaces the tool list. An empty array restores every tool and command.
    /// </summary>
    [JsonPropertyName("tools")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<IReadOnlyList<string>?>))]
    public MaybeUnset<IReadOnlyList<string>?> Tools { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(UpdateAiAgentRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AllowPlatformTools, other.AllowPlatformTools)
        && global::Hyperfluid.Equality.Equal(Budgets, other.Budgets)
        && global::Hyperfluid.Equality.Equal(Context, other.Context)
        && global::Hyperfluid.Equality.Equal(DataSources, other.DataSources)
        && global::Hyperfluid.Equality.Equal(Decisions, other.Decisions)
        && global::Hyperfluid.Equality.Equal(Description, other.Description)
        && global::Hyperfluid.Equality.Equal(DesiredState, other.DesiredState)
        && global::Hyperfluid.Equality.Equal(DetachServiceAccount, other.DetachServiceAccount)
        && global::Hyperfluid.Equality.Equal(Egress, other.Egress)
        && global::Hyperfluid.Equality.Equal(Inference, other.Inference)
        && global::Hyperfluid.Equality.Equal(Interfaces, other.Interfaces)
        && global::Hyperfluid.Equality.Equal(Mail, other.Mail)
        && global::Hyperfluid.Equality.Equal(Mission, other.Mission)
        && global::Hyperfluid.Equality.Equal(QuestionSet, other.QuestionSet)
        && global::Hyperfluid.Equality.Equal(ServiceAccountId, other.ServiceAccountId)
        && global::Hyperfluid.Equality.Equal(Speciality, other.Speciality)
        && global::Hyperfluid.Equality.Equal(SubagentOf, other.SubagentOf)
        && global::Hyperfluid.Equality.Equal(SystemPrompt, other.SystemPrompt)
        && global::Hyperfluid.Equality.Equal(Tools, other.Tools)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AllowPlatformTools));
        hash.Add(global::Hyperfluid.Equality.Hash(Budgets));
        hash.Add(global::Hyperfluid.Equality.Hash(Context));
        hash.Add(global::Hyperfluid.Equality.Hash(DataSources));
        hash.Add(global::Hyperfluid.Equality.Hash(Decisions));
        hash.Add(global::Hyperfluid.Equality.Hash(Description));
        hash.Add(global::Hyperfluid.Equality.Hash(DesiredState));
        hash.Add(global::Hyperfluid.Equality.Hash(DetachServiceAccount));
        hash.Add(global::Hyperfluid.Equality.Hash(Egress));
        hash.Add(global::Hyperfluid.Equality.Hash(Inference));
        hash.Add(global::Hyperfluid.Equality.Hash(Interfaces));
        hash.Add(global::Hyperfluid.Equality.Hash(Mail));
        hash.Add(global::Hyperfluid.Equality.Hash(Mission));
        hash.Add(global::Hyperfluid.Equality.Hash(QuestionSet));
        hash.Add(global::Hyperfluid.Equality.Hash(ServiceAccountId));
        hash.Add(global::Hyperfluid.Equality.Hash(Speciality));
        hash.Add(global::Hyperfluid.Equality.Hash(SubagentOf));
        hash.Add(global::Hyperfluid.Equality.Hash(SystemPrompt));
        hash.Add(global::Hyperfluid.Equality.Hash(Tools));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
