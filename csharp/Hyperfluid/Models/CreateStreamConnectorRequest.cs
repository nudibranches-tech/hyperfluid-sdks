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
/// A create. Not <c>Debug</c>: it carries the credentials.
/// </summary>
public sealed partial record CreateStreamConnectorRequest
{
    /// <summary>
    /// The config of the kind: <c>{"&lt;member&gt;": {...}}</c>, exactly the member the kind names.
    /// </summary>
    [JsonPropertyName("config")]
    public required IReadOnlyDictionary<string, JsonNode> Config { get; init; }

    /// <summary>
    /// Secret values (<c>token</c>, <c>username</c>, <c>password</c> as the kind allows). Never
    /// returned.
    /// </summary>
    [JsonPropertyName("credentials")]
    public IReadOnlyDictionary<string, string>? Credentials { get; init; }

    /// <summary>The <c>kafka_service_id</c> property.</summary>
    [JsonPropertyName("kafka_service_id")]
    public required Guid KafkaServiceId { get; init; }

    /// <summary>
    /// A kind of the catalog (<c>GET .../stream-connectors/catalog</c>). Immutable.
    /// </summary>
    [JsonPropertyName("kind")]
    public required string Kind { get; init; }

    /// <summary>
    /// A DNS label, unique in the environment.
    /// </summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>The <c>state</c> property.</summary>
    [JsonPropertyName("state")]
    public StreamConnectorStateDto? State { get; init; }

    /// <summary>
    /// At most the catalog maximum of the kind. Absent: the catalog default.
    /// </summary>
    [JsonPropertyName("tasks_max")]
    public int? TasksMax { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CreateStreamConnectorRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Config, other.Config)
        && global::Hyperfluid.Equality.Equal(Credentials, other.Credentials)
        && global::Hyperfluid.Equality.Equal(KafkaServiceId, other.KafkaServiceId)
        && global::Hyperfluid.Equality.Equal(Kind, other.Kind)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(State, other.State)
        && global::Hyperfluid.Equality.Equal(TasksMax, other.TasksMax)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Config));
        hash.Add(global::Hyperfluid.Equality.Hash(Credentials));
        hash.Add(global::Hyperfluid.Equality.Hash(KafkaServiceId));
        hash.Add(global::Hyperfluid.Equality.Hash(Kind));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(State));
        hash.Add(global::Hyperfluid.Equality.Hash(TasksMax));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
