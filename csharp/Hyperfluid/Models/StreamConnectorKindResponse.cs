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
/// One kind of the closed connector catalog.
/// </summary>
public sealed partial record StreamConnectorKindResponse
{
    /// <summary>
    /// The JSON Schema of the config member of this kind (<c>x-config-key</c> names the member of
    /// the request's <c>config</c> object that holds it).
    /// </summary>
    [JsonPropertyName("config_schema")]
    public required IReadOnlyDictionary<string, JsonNode> ConfigSchema { get; init; }

    /// <summary>
    /// The <c>tasks_max</c> a connector of this kind gets when the request leaves it out.
    /// </summary>
    [JsonPropertyName("default_tasks_max")]
    public required int DefaultTasksMax { get; init; }

    /// <summary>The <c>direction</c> property.</summary>
    [JsonPropertyName("direction")]
    public required ConnectorDirectionDto Direction { get; init; }

    /// <summary>The <c>display_name</c> property.</summary>
    [JsonPropertyName("display_name")]
    public required string DisplayName { get; init; }

    /// <summary>
    /// The connector dials a host outside the platform: it needs the organization's
    /// <c>stream_connect_external_endpoints</c> rule.
    /// </summary>
    [JsonPropertyName("external_endpoint")]
    public required bool ExternalEndpoint { get; init; }

    /// <summary>
    /// <c>postgres-cdc</c>, <c>iceberg-sink</c>, <c>http-sink</c>, <c>s3-sink</c>, <c>s3-source</c>, <c>jdbc-sink</c>,
    /// <c>mqtt-source</c> or <c>mqtt-sink</c>.
    /// </summary>
    [JsonPropertyName("kind")]
    public required string Kind { get; init; }

    /// <summary>The <c>license</c> property.</summary>
    [JsonPropertyName("license")]
    public required string License { get; init; }

    /// <summary>
    /// The most <c>tasks_max</c> a connector of this kind accepts.
    /// </summary>
    [JsonPropertyName("max_tasks_max")]
    public required int MaxTasksMax { get; init; }

    /// <summary>The <c>plugin_version</c> property.</summary>
    [JsonPropertyName("plugin_version")]
    public required string PluginVersion { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(StreamConnectorKindResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ConfigSchema, other.ConfigSchema)
        && global::Hyperfluid.Equality.Equal(DefaultTasksMax, other.DefaultTasksMax)
        && global::Hyperfluid.Equality.Equal(Direction, other.Direction)
        && global::Hyperfluid.Equality.Equal(DisplayName, other.DisplayName)
        && global::Hyperfluid.Equality.Equal(ExternalEndpoint, other.ExternalEndpoint)
        && global::Hyperfluid.Equality.Equal(Kind, other.Kind)
        && global::Hyperfluid.Equality.Equal(License, other.License)
        && global::Hyperfluid.Equality.Equal(MaxTasksMax, other.MaxTasksMax)
        && global::Hyperfluid.Equality.Equal(PluginVersion, other.PluginVersion)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ConfigSchema));
        hash.Add(global::Hyperfluid.Equality.Hash(DefaultTasksMax));
        hash.Add(global::Hyperfluid.Equality.Hash(Direction));
        hash.Add(global::Hyperfluid.Equality.Hash(DisplayName));
        hash.Add(global::Hyperfluid.Equality.Hash(ExternalEndpoint));
        hash.Add(global::Hyperfluid.Equality.Hash(Kind));
        hash.Add(global::Hyperfluid.Equality.Hash(License));
        hash.Add(global::Hyperfluid.Equality.Hash(MaxTasksMax));
        hash.Add(global::Hyperfluid.Equality.Hash(PluginVersion));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
