// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>PatchAirflowCrdRequestBody</c> object.</summary>
public sealed partial record PatchAirflowCrdRequestBody
{
    /// <summary>
    /// Replace the <c>airflow.cfg</c> overrides. Omitted = unchanged; an empty map
    /// clears them. Platform-owned keys are refused with a 400 listing them.
    /// </summary>
    [JsonPropertyName("config")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<IReadOnlyDictionary<string, string>?>))]
    public MaybeUnset<IReadOnlyDictionary<string, string>?> Config { get; init; }

    /// <summary>
    /// Optional description (DB-only, not stored in the CRD).
    /// </summary>
    [JsonPropertyName("description")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<string?>))]
    public MaybeUnset<string?> Description { get; init; }

    /// <summary>The <c>egress</c> property.</summary>
    [JsonPropertyName("egress")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<AirflowEgressRequest?>))]
    public MaybeUnset<AirflowEgressRequest?> Egress { get; init; }

    /// <summary>
    /// The <c>generation</c> of the <c>GET .../crd</c> the egress form was filled from.
    /// With <c>egress</c>, the <c>PATCH</c> is refused with <c>409</c> (<c>fields:
    /// ["AIRFLOW_EGRESS_CHANGED"]</c>) when the environment's spec changed since,
    /// so a stale form never re-adds what someone else just removed. Ignored
    /// without <c>egress</c>; omitted = no check.
    /// </summary>
    [JsonPropertyName("egress_generation")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<long?>))]
    public MaybeUnset<long?> EgressGeneration { get; init; }

    /// <summary>The <c>node_tier</c> property.</summary>
    [JsonPropertyName("node_tier")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<AirflowNodeTier?>))]
    public MaybeUnset<AirflowNodeTier?> NodeTier { get; init; }

    /// <summary>
    /// Override the platform Airflow runtime image. Omitted = unchanged;
    /// <c>null</c> (or an empty string) clears the pin back to the platform default.
    /// </summary>
    [JsonPropertyName("runtime_image")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<string?>))]
    public MaybeUnset<string?> RuntimeImage { get; init; }

    /// <summary>
    /// Sleep mode: scale all components to 0.
    /// </summary>
    [JsonPropertyName("sleep_mode")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<bool?>))]
    public MaybeUnset<bool?> SleepMode { get; init; }

    /// <summary>
    /// User-defined tags (DB-only, not stored in the CRD).
    /// </summary>
    [JsonPropertyName("tags")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<IReadOnlyList<string>?>))]
    public MaybeUnset<IReadOnlyList<string>?> Tags { get; init; }

    /// <summary>
    /// Replace the task namespace's <c>count/pods</c> ceiling. Omitted = unchanged;
    /// <c>0</c> clears it back to the platform default.
    /// </summary>
    [JsonPropertyName("task_quota_max_pods")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<int?>))]
    public MaybeUnset<int?> TaskQuotaMaxPods { get; init; }

    /// <summary>
    /// Deferrable-operator (triggerer) support.
    /// </summary>
    [JsonPropertyName("triggerer_enabled")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<bool?>))]
    public MaybeUnset<bool?> TriggererEnabled { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(PatchAirflowCrdRequestBody? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Config, other.Config)
        && global::Hyperfluid.Equality.Equal(Description, other.Description)
        && global::Hyperfluid.Equality.Equal(Egress, other.Egress)
        && global::Hyperfluid.Equality.Equal(EgressGeneration, other.EgressGeneration)
        && global::Hyperfluid.Equality.Equal(NodeTier, other.NodeTier)
        && global::Hyperfluid.Equality.Equal(RuntimeImage, other.RuntimeImage)
        && global::Hyperfluid.Equality.Equal(SleepMode, other.SleepMode)
        && global::Hyperfluid.Equality.Equal(Tags, other.Tags)
        && global::Hyperfluid.Equality.Equal(TaskQuotaMaxPods, other.TaskQuotaMaxPods)
        && global::Hyperfluid.Equality.Equal(TriggererEnabled, other.TriggererEnabled)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Config));
        hash.Add(global::Hyperfluid.Equality.Hash(Description));
        hash.Add(global::Hyperfluid.Equality.Hash(Egress));
        hash.Add(global::Hyperfluid.Equality.Hash(EgressGeneration));
        hash.Add(global::Hyperfluid.Equality.Hash(NodeTier));
        hash.Add(global::Hyperfluid.Equality.Hash(RuntimeImage));
        hash.Add(global::Hyperfluid.Equality.Hash(SleepMode));
        hash.Add(global::Hyperfluid.Equality.Hash(Tags));
        hash.Add(global::Hyperfluid.Equality.Hash(TaskQuotaMaxPods));
        hash.Add(global::Hyperfluid.Equality.Hash(TriggererEnabled));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
