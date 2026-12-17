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
/// Audit payload for a change of a desktop's transport override (ADR-0094).
/// Read only since ADR-0097: nothing writes it any more.
/// <c>None</c> on either side is "follow the default".
/// </summary>
public sealed partial record VirtualDesktopTransportLog
{
    /// <summary>The <c>from</c> property.</summary>
    [JsonPropertyName("from")]
    public DesktopTransport? From { get; init; }

    /// <summary>
    /// The reason a break-glass holder gave. Absent for the owner.
    /// </summary>
    [JsonPropertyName("reason")]
    public string? Reason { get; init; }

    /// <summary>The <c>to</c> property.</summary>
    [JsonPropertyName("to")]
    public DesktopTransport? To { get; init; }

    /// <summary>The <c>virtual_machine_id</c> property.</summary>
    [JsonPropertyName("virtual_machine_id")]
    public required Guid VirtualMachineId { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(VirtualDesktopTransportLog? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(From, other.From)
        && global::Hyperfluid.Equality.Equal(Reason, other.Reason)
        && global::Hyperfluid.Equality.Equal(To, other.To)
        && global::Hyperfluid.Equality.Equal(VirtualMachineId, other.VirtualMachineId)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(From));
        hash.Add(global::Hyperfluid.Equality.Hash(Reason));
        hash.Add(global::Hyperfluid.Equality.Hash(To));
        hash.Add(global::Hyperfluid.Equality.Hash(VirtualMachineId));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
