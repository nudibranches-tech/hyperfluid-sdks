// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>CreateFlinkHfDeploymentRequest</c> object.</summary>
public sealed partial record CreateFlinkHfDeploymentRequest
{
    /// <summary>The <c>autoscaler</c> property.</summary>
    [JsonPropertyName("autoscaler")]
    public FlinkAutoscalerDto? Autoscaler { get; init; }

    /// <summary>
    /// A Flink version (<c>v2_2</c>). Absent: the platform's, resolved by the platform and then
    /// kept for the life of the deployment.
    /// </summary>
    [JsonPropertyName("flink_version")]
    public string? FlinkVersion { get; init; }

    /// <summary>The <c>iceberg_catalogs</c> property.</summary>
    [JsonPropertyName("iceberg_catalogs")]
    public IReadOnlyList<FlinkIcebergCatalogDto>? IcebergCatalogs { get; init; }

    /// <summary>
    /// Needs <c>flink_version</c>. Absent: the platform's image of the version.
    /// </summary>
    [JsonPropertyName("image")]
    public string? Image { get; init; }

    /// <summary>The <c>job</c> property.</summary>
    [JsonPropertyName("job")]
    public FlinkJobDto? Job { get; init; }

    /// <summary>The <c>job_manager</c> property.</summary>
    [JsonPropertyName("job_manager")]
    public required FlinkResourcesDto JobManager { get; init; }

    /// <summary>The <c>kafka_clients</c> property.</summary>
    [JsonPropertyName("kafka_clients")]
    public IReadOnlyList<FlinkKafkaClientDto>? KafkaClients { get; init; }

    /// <summary>The <c>mode</c> property.</summary>
    [JsonPropertyName("mode")]
    public required FlinkDeploymentModeDto Mode { get; init; }

    /// <summary>The <c>postgres</c> property.</summary>
    [JsonPropertyName("postgres")]
    public IReadOnlyList<FlinkPostgresDto>? Postgres { get; init; }

    /// <summary>The <c>savepoints</c> property.</summary>
    [JsonPropertyName("savepoints")]
    public FlinkSavepointPolicyDto? Savepoints { get; init; }

    /// <summary>
    /// A <c>session</c> deployment only.
    /// </summary>
    [JsonPropertyName("sql_gateway")]
    public bool? SqlGateway { get; init; }

    /// <summary>The <c>task_manager</c> property.</summary>
    [JsonPropertyName("task_manager")]
    public required FlinkTaskManagerDto TaskManager { get; init; }

    /// <summary>
    /// Lowercase letters, digits and <c>-</c>, at most 40 characters; may not start with <c>hf-</c>.
    /// </summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CreateFlinkHfDeploymentRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Autoscaler, other.Autoscaler)
        && global::Hyperfluid.Equality.Equal(FlinkVersion, other.FlinkVersion)
        && global::Hyperfluid.Equality.Equal(IcebergCatalogs, other.IcebergCatalogs)
        && global::Hyperfluid.Equality.Equal(Image, other.Image)
        && global::Hyperfluid.Equality.Equal(Job, other.Job)
        && global::Hyperfluid.Equality.Equal(JobManager, other.JobManager)
        && global::Hyperfluid.Equality.Equal(KafkaClients, other.KafkaClients)
        && global::Hyperfluid.Equality.Equal(Mode, other.Mode)
        && global::Hyperfluid.Equality.Equal(Postgres, other.Postgres)
        && global::Hyperfluid.Equality.Equal(Savepoints, other.Savepoints)
        && global::Hyperfluid.Equality.Equal(SqlGateway, other.SqlGateway)
        && global::Hyperfluid.Equality.Equal(TaskManager, other.TaskManager)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Autoscaler));
        hash.Add(global::Hyperfluid.Equality.Hash(FlinkVersion));
        hash.Add(global::Hyperfluid.Equality.Hash(IcebergCatalogs));
        hash.Add(global::Hyperfluid.Equality.Hash(Image));
        hash.Add(global::Hyperfluid.Equality.Hash(Job));
        hash.Add(global::Hyperfluid.Equality.Hash(JobManager));
        hash.Add(global::Hyperfluid.Equality.Hash(KafkaClients));
        hash.Add(global::Hyperfluid.Equality.Hash(Mode));
        hash.Add(global::Hyperfluid.Equality.Hash(Postgres));
        hash.Add(global::Hyperfluid.Equality.Hash(Savepoints));
        hash.Add(global::Hyperfluid.Equality.Hash(SqlGateway));
        hash.Add(global::Hyperfluid.Equality.Hash(TaskManager));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
