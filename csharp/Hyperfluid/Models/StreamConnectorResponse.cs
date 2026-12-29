// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>StreamConnectorResponse</c> object.</summary>
public sealed partial record StreamConnectorResponse
{
    /// <summary>The <c>config</c> property.</summary>
    [JsonPropertyName("config")]
    public required IReadOnlyDictionary<string, JsonNode> Config { get; init; }

    /// <summary>
    /// The Kafka Connect state of the connector (<c>RUNNING</c>, <c>FAILED</c>...).
    /// </summary>
    [JsonPropertyName("connector_state")]
    public string? ConnectorState { get; init; }

    /// <summary>The <c>created_at</c> property.</summary>
    [JsonPropertyName("created_at")]
    public required DateTimeOffset CreatedAt { get; init; }

    /// <summary>The <c>harbor_id</c> property.</summary>
    [JsonPropertyName("harbor_id")]
    public required Guid HarborId { get; init; }

    /// <summary>
    /// Whether the connector holds credentials. Their values are never returned.
    /// </summary>
    [JsonPropertyName("has_credentials")]
    public required bool HasCredentials { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required Guid Id { get; init; }

    /// <summary>The <c>kafka_service_id</c> property.</summary>
    [JsonPropertyName("kafka_service_id")]
    public required Guid KafkaServiceId { get; init; }

    /// <summary>The <c>kind</c> property.</summary>
    [JsonPropertyName("kind")]
    public required string Kind { get; init; }

    /// <summary>The <c>message</c> property.</summary>
    [JsonPropertyName("message")]
    public string? Message { get; init; }

    /// <summary>The <c>name</c> property.</summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>The <c>organization_id</c> property.</summary>
    [JsonPropertyName("organization_id")]
    public required Guid OrganizationId { get; init; }

    /// <summary>
    /// <c>Pending</c>, <c>Running</c>, <c>Paused</c>, <c>Stopped</c>, <c>Failed</c> or <c>Deleting</c>.
    /// </summary>
    [JsonPropertyName("phase")]
    public required string Phase { get; init; }

    /// <summary>The <c>state</c> property.</summary>
    [JsonPropertyName("state")]
    public StreamConnectorStateDto? State { get; init; }

    /// <summary>The <c>tasks</c> property.</summary>
    [JsonPropertyName("tasks")]
    public required IReadOnlyList<StreamConnectorTaskResponse> Tasks { get; init; }

    /// <summary>The <c>tasks_max</c> property.</summary>
    [JsonPropertyName("tasks_max")]
    public int? TasksMax { get; init; }

    /// <summary>The <c>updated_at</c> property.</summary>
    [JsonPropertyName("updated_at")]
    public required DateTimeOffset UpdatedAt { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(StreamConnectorResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Config, other.Config)
        && global::Hyperfluid.Equality.Equal(ConnectorState, other.ConnectorState)
        && global::Hyperfluid.Equality.Equal(CreatedAt, other.CreatedAt)
        && global::Hyperfluid.Equality.Equal(HarborId, other.HarborId)
        && global::Hyperfluid.Equality.Equal(HasCredentials, other.HasCredentials)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(KafkaServiceId, other.KafkaServiceId)
        && global::Hyperfluid.Equality.Equal(Kind, other.Kind)
        && global::Hyperfluid.Equality.Equal(Message, other.Message)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(OrganizationId, other.OrganizationId)
        && global::Hyperfluid.Equality.Equal(Phase, other.Phase)
        && global::Hyperfluid.Equality.Equal(State, other.State)
        && global::Hyperfluid.Equality.Equal(Tasks, other.Tasks)
        && global::Hyperfluid.Equality.Equal(TasksMax, other.TasksMax)
        && global::Hyperfluid.Equality.Equal(UpdatedAt, other.UpdatedAt)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Config));
        hash.Add(global::Hyperfluid.Equality.Hash(ConnectorState));
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(HarborId));
        hash.Add(global::Hyperfluid.Equality.Hash(HasCredentials));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(KafkaServiceId));
        hash.Add(global::Hyperfluid.Equality.Hash(Kind));
        hash.Add(global::Hyperfluid.Equality.Hash(Message));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationId));
        hash.Add(global::Hyperfluid.Equality.Hash(Phase));
        hash.Add(global::Hyperfluid.Equality.Hash(State));
        hash.Add(global::Hyperfluid.Equality.Hash(Tasks));
        hash.Add(global::Hyperfluid.Equality.Hash(TasksMax));
        hash.Add(global::Hyperfluid.Equality.Hash(UpdatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
