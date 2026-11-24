// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>CreateServiceLinkRequestBody</c> object.</summary>
public sealed partial record CreateServiceLinkRequestBody
{
    /// <summary>The <c>consumer</c> property.</summary>
    [JsonPropertyName("consumer")]
    public required ServiceRef Consumer { get; init; }

    /// <summary>The <c>target</c> property.</summary>
    [JsonPropertyName("target")]
    public required ServiceRef Target { get; init; }

    /// <summary>
    /// The ports of a virtual machine target this link opens, by the names the
    /// VM declares them under. A virtual machine target needs this or a
    /// non-empty <c>target_ports</c>: a link opens the explicit list it was created
    /// with, never every declared port and never one declared later.
    /// </summary>
    [JsonPropertyName("target_port_names")]
    public IReadOnlyList<string>? TargetPortNames { get; init; }

    /// <summary>
    /// Specific target ports to open. Empty ⇒ the operator resolves the default
    /// (a ContainerApp's primary port, or a fixed-port kind's known port).
    /// </summary>
    [JsonPropertyName("target_ports")]
    public IReadOnlyList<ServiceLinkPort>? TargetPorts { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CreateServiceLinkRequestBody? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Consumer, other.Consumer)
        && global::Hyperfluid.Equality.Equal(Target, other.Target)
        && global::Hyperfluid.Equality.Equal(TargetPortNames, other.TargetPortNames)
        && global::Hyperfluid.Equality.Equal(TargetPorts, other.TargetPorts)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Consumer));
        hash.Add(global::Hyperfluid.Equality.Hash(Target));
        hash.Add(global::Hyperfluid.Equality.Hash(TargetPortNames));
        hash.Add(global::Hyperfluid.Equality.Hash(TargetPorts));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
