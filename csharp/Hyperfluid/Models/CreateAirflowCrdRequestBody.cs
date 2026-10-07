// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>CreateAirflowCrdRequestBody</c> object.</summary>
public sealed partial record CreateAirflowCrdRequestBody
{
    /// <summary>
    /// <c>airflow.cfg</c> overrides as <c>section.key</c> → value (rendered as
    /// <c>AIRFLOW__SECTION__KEY</c>). Platform-owned keys — executor, auth,
    /// execution API, database, remote logging, secrets backend — are refused
    /// with a 400 listing them.
    /// </summary>
    [JsonPropertyName("config")]
    public IReadOnlyDictionary<string, string>? Config { get; init; }

    /// <summary>
    /// Name of an existing bucket (in the Harbor namespace) to use for DAG
    /// delivery. When omitted, the operator provisions a dedicated HFBucket
    /// <c>{name}-airflow</c> (ADR-0021 §1).
    /// </summary>
    [JsonPropertyName("dag_bucket_ref")]
    public string? DagBucketRef { get; init; }

    /// <summary>
    /// Optional description (DB-only, not stored in the CRD).
    /// </summary>
    [JsonPropertyName("description")]
    public string? Description { get; init; }

    /// <summary>The <c>egress</c> property.</summary>
    [JsonPropertyName("egress")]
    public AirflowEgressRequest? Egress { get; init; }

    /// <summary>
    /// Must be a valid slug: lowercase letters, digits, and hyphens only; cannot start or end with a hyphen.
    /// </summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>The <c>node_tier</c> property.</summary>
    [JsonPropertyName("node_tier")]
    public AirflowNodeTier? NodeTier { get; init; }

    /// <summary>
    /// Name of an existing <c>ManagedPostgreSQL</c> (in the Harbor namespace) to host
    /// Airflow's metadata DB. When omitted, the operator provisions a dedicated
    /// <c>ManagedPostgreSQL</c>.
    /// </summary>
    [JsonPropertyName("postgres_ref")]
    public string? PostgresRef { get; init; }

    /// <summary>
    /// Override the platform Airflow runtime image. When omitted, the
    /// operator-default image is used.
    /// </summary>
    [JsonPropertyName("runtime_image")]
    public string? RuntimeImage { get; init; }

    /// <summary>
    /// Sleep mode: scale all components to 0 (schedules stop firing).
    /// </summary>
    [JsonPropertyName("sleep_mode")]
    public bool? SleepMode { get; init; }

    /// <summary>
    /// User-defined tags (DB-only, not stored in the CRD).
    /// </summary>
    [JsonPropertyName("tags")]
    public IReadOnlyList<string>? Tags { get; init; }

    /// <summary>
    /// <c>count/pods</c> ceiling for the environment's task namespace. Omitted or
    /// <c>0</c> leaves the platform default in charge (nothing is persisted).
    /// </summary>
    [JsonPropertyName("task_quota_max_pods")]
    public int? TaskQuotaMaxPods { get; init; }

    /// <summary>
    /// Deferrable-operator (triggerer) support. Defaults to enabled
    /// (ADR-0019 §2).
    /// </summary>
    [JsonPropertyName("triggerer_enabled")]
    public bool? TriggererEnabled { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CreateAirflowCrdRequestBody? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Config, other.Config)
        && global::Hyperfluid.Equality.Equal(DagBucketRef, other.DagBucketRef)
        && global::Hyperfluid.Equality.Equal(Description, other.Description)
        && global::Hyperfluid.Equality.Equal(Egress, other.Egress)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(NodeTier, other.NodeTier)
        && global::Hyperfluid.Equality.Equal(PostgresRef, other.PostgresRef)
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
        hash.Add(global::Hyperfluid.Equality.Hash(DagBucketRef));
        hash.Add(global::Hyperfluid.Equality.Hash(Description));
        hash.Add(global::Hyperfluid.Equality.Hash(Egress));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(NodeTier));
        hash.Add(global::Hyperfluid.Equality.Hash(PostgresRef));
        hash.Add(global::Hyperfluid.Equality.Hash(RuntimeImage));
        hash.Add(global::Hyperfluid.Equality.Hash(SleepMode));
        hash.Add(global::Hyperfluid.Equality.Hash(Tags));
        hash.Add(global::Hyperfluid.Equality.Hash(TaskQuotaMaxPods));
        hash.Add(global::Hyperfluid.Equality.Hash(TriggererEnabled));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
