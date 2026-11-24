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
/// A service link as surfaced to the console UI. Built directly from the CRD —
/// there is no database row (links are pure custom resources).
/// </summary>
public sealed partial record ServiceLinkResponse
{
    /// <summary>The <c>consumer</c> property.</summary>
    [JsonPropertyName("consumer")]
    public required ServiceRef Consumer { get; init; }

    /// <summary>The <c>harbor</c> property.</summary>
    [JsonPropertyName("harbor")]
    public required HarborRef Harbor { get; init; }

    /// <summary>
    /// The CRD object name (also the link's identifier within a harbor).
    /// </summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>
    /// The <c>(port, protocol)</c> pairs the operator opened for this link; empty
    /// until it has reconciled.
    /// </summary>
    [JsonPropertyName("ports")]
    public required IReadOnlyList<ServiceLinkPort> Ports { get; init; }

    /// <summary>
    /// Aggregate readiness from the CRD status conditions.
    /// </summary>
    [JsonPropertyName("ready")]
    public required bool Ready { get; init; }

    /// <summary>The <c>target</c> property.</summary>
    [JsonPropertyName("target")]
    public required ServiceRef Target { get; init; }

    /// <summary>
    /// The virtual machine ports the link was created to open, by name. Set on
    /// the create response only: the list and the environment map are served
    /// from the read model, which projects the resolved <c>ports</c> below and not
    /// the request.
    /// </summary>
    [JsonPropertyName("target_port_names")]
    public required IReadOnlyList<string> TargetPortNames { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ServiceLinkResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Consumer, other.Consumer)
        && global::Hyperfluid.Equality.Equal(Harbor, other.Harbor)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(Ports, other.Ports)
        && global::Hyperfluid.Equality.Equal(Ready, other.Ready)
        && global::Hyperfluid.Equality.Equal(Target, other.Target)
        && global::Hyperfluid.Equality.Equal(TargetPortNames, other.TargetPortNames)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Consumer));
        hash.Add(global::Hyperfluid.Equality.Hash(Harbor));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(Ports));
        hash.Add(global::Hyperfluid.Equality.Hash(Ready));
        hash.Add(global::Hyperfluid.Equality.Hash(Target));
        hash.Add(global::Hyperfluid.Equality.Hash(TargetPortNames));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
