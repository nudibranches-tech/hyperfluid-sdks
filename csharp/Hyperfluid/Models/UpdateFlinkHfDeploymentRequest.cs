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
/// A change to a deployment. Every field that is present replaces the stored one, and an
/// explicit <c>null</c> on <c>autoscaler</c> or <c>savepoints</c> removes it; <c>mode</c>,
/// the Flink version and the image cannot change (a new version goes through the
/// <c>upgrade_version</c> action, H32).
/// </summary>
public sealed partial record UpdateFlinkHfDeploymentRequest
{
    /// <summary>The <c>autoscaler</c> property.</summary>
    [JsonPropertyName("autoscaler")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<FlinkAutoscalerDto?>))]
    public MaybeUnset<FlinkAutoscalerDto?> Autoscaler { get; init; }

    /// <summary>The <c>iceberg_catalogs</c> property.</summary>
    [JsonPropertyName("iceberg_catalogs")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<IReadOnlyList<FlinkIcebergCatalogDto>?>))]
    public MaybeUnset<IReadOnlyList<FlinkIcebergCatalogDto>?> IcebergCatalogs { get; init; }

    /// <summary>The <c>job</c> property.</summary>
    [JsonPropertyName("job")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<FlinkJobDto?>))]
    public MaybeUnset<FlinkJobDto?> Job { get; init; }

    /// <summary>The <c>job_manager</c> property.</summary>
    [JsonPropertyName("job_manager")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<FlinkResourcesDto?>))]
    public MaybeUnset<FlinkResourcesDto?> JobManager { get; init; }

    /// <summary>The <c>kafka_clients</c> property.</summary>
    [JsonPropertyName("kafka_clients")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<IReadOnlyList<FlinkKafkaClientDto>?>))]
    public MaybeUnset<IReadOnlyList<FlinkKafkaClientDto>?> KafkaClients { get; init; }

    /// <summary>The <c>postgres</c> property.</summary>
    [JsonPropertyName("postgres")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<IReadOnlyList<FlinkPostgresDto>?>))]
    public MaybeUnset<IReadOnlyList<FlinkPostgresDto>?> Postgres { get; init; }

    /// <summary>The <c>savepoints</c> property.</summary>
    [JsonPropertyName("savepoints")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<FlinkSavepointPolicyDto?>))]
    public MaybeUnset<FlinkSavepointPolicyDto?> Savepoints { get; init; }

    /// <summary>The <c>task_manager</c> property.</summary>
    [JsonPropertyName("task_manager")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<FlinkTaskManagerDto?>))]
    public MaybeUnset<FlinkTaskManagerDto?> TaskManager { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(UpdateFlinkHfDeploymentRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Autoscaler, other.Autoscaler)
        && global::Hyperfluid.Equality.Equal(IcebergCatalogs, other.IcebergCatalogs)
        && global::Hyperfluid.Equality.Equal(Job, other.Job)
        && global::Hyperfluid.Equality.Equal(JobManager, other.JobManager)
        && global::Hyperfluid.Equality.Equal(KafkaClients, other.KafkaClients)
        && global::Hyperfluid.Equality.Equal(Postgres, other.Postgres)
        && global::Hyperfluid.Equality.Equal(Savepoints, other.Savepoints)
        && global::Hyperfluid.Equality.Equal(TaskManager, other.TaskManager)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Autoscaler));
        hash.Add(global::Hyperfluid.Equality.Hash(IcebergCatalogs));
        hash.Add(global::Hyperfluid.Equality.Hash(Job));
        hash.Add(global::Hyperfluid.Equality.Hash(JobManager));
        hash.Add(global::Hyperfluid.Equality.Hash(KafkaClients));
        hash.Add(global::Hyperfluid.Equality.Hash(Postgres));
        hash.Add(global::Hyperfluid.Equality.Hash(Savepoints));
        hash.Add(global::Hyperfluid.Equality.Hash(TaskManager));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
