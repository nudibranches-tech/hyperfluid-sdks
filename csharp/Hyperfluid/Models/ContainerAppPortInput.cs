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
/// One port the container listens on.
/// </summary>
public sealed partial record ContainerAppPortInput
{
    /// <summary>The <c>app_protocol</c> property.</summary>
    [JsonPropertyName("app_protocol")]
    public AppProtocol? AppProtocol { get; init; }

    /// <summary>
    /// Port the container listens on.
    /// </summary>
    [JsonPropertyName("container_port")]
    public required int ContainerPort { get; init; }

    /// <summary>
    /// Name of the port, unique within the app, e.g. <c>http</c> or <c>metrics</c>.
    /// DNS-1123 label, at most 15 characters (a Kubernetes <c>ServicePort.name</c>).
    /// </summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>
    /// Marks the port that public routes and the default health probe target.
    /// Optional when the app declares a single port with an <c>app_protocol</c>.
    /// </summary>
    [JsonPropertyName("primary")]
    public bool? Primary { get; init; }

    /// <summary>The <c>protocol</c> property.</summary>
    [JsonPropertyName("protocol")]
    public PortProtocol? Protocol { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ContainerAppPortInput? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AppProtocol, other.AppProtocol)
        && global::Hyperfluid.Equality.Equal(ContainerPort, other.ContainerPort)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(Primary, other.Primary)
        && global::Hyperfluid.Equality.Equal(Protocol, other.Protocol)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AppProtocol));
        hash.Add(global::Hyperfluid.Equality.Hash(ContainerPort));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(Primary));
        hash.Add(global::Hyperfluid.Equality.Hash(Protocol));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
