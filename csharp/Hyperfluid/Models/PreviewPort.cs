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
/// One previewable port. <c>declared</c> and <c>detected</c> are independent: a declared
/// port with nothing listening is still offered (the user may be about to start
/// the dev server), and a detected port nobody declared is offered too.
/// </summary>
public sealed partial record PreviewPort
{
    /// <summary>
    /// In the workstation's <c>spec.preview.ports</c>.
    /// </summary>
    [JsonPropertyName("declared")]
    public required bool Declared { get; init; }

    /// <summary>
    /// Answering HTTP inside the pod right now, per <c>hf-ws-daemon</c>. Always
    /// <c>false</c> when the daemon is unreachable — the console cannot tell "not
    /// listening" from "cannot ask".
    /// </summary>
    [JsonPropertyName("detected")]
    public required bool Detected { get; init; }

    /// <summary>The <c>port</c> property.</summary>
    [JsonPropertyName("port")]
    public required int Port { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(PreviewPort? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Declared, other.Declared)
        && global::Hyperfluid.Equality.Equal(Detected, other.Detected)
        && global::Hyperfluid.Equality.Equal(Port, other.Port)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Declared));
        hash.Add(global::Hyperfluid.Equality.Hash(Detected));
        hash.Add(global::Hyperfluid.Equality.Hash(Port));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
