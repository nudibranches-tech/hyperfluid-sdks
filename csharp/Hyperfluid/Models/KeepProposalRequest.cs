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
/// "Keep" one or more proposed edits (each as the Builder wrote it, or with the person's own
/// words), or "Keep and build".
/// </summary>
public sealed partial record KeepProposalRequest
{
    /// <summary>
    /// Keep and build: once the edits are written, the edits not kept are dropped and the
    /// instruction becomes a Plan revision with a Task for it, then a run.
    /// </summary>
    [JsonPropertyName("build")]
    public bool? Build { get; init; }

    /// <summary>
    /// The edits to keep; every edit still proposed when absent.
    /// </summary>
    [JsonPropertyName("edits")]
    public IReadOnlyList<KeptEdit>? Edits { get; init; }

    /// <summary>
    /// The items to keep as the Builder wrote them, by the key their delta names
    /// (<c>&lt;node&gt;/&lt;kind&gt;/&lt;id&gt;</c>): what a row of the Change's Spec tab sends. Added to <c>edits</c>.
    /// </summary>
    [JsonPropertyName("keys")]
    public IReadOnlyList<string>? Keys { get; init; }

    /// <summary>
    /// The proposal's <c>version</c> as the person read it. Required to keep every edit (neither
    /// <c>edits</c> nor <c>keys</c>); when given, a proposal whose edits changed since (a run added some, a
    /// person dropped some) is refused, 409 <c>proposal_moved</c>, so nothing the person never saw is
    /// kept, nor dropped by "Keep and build".
    /// </summary>
    [JsonPropertyName("version")]
    public string? Version { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(KeepProposalRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Build, other.Build)
        && global::Hyperfluid.Equality.Equal(Edits, other.Edits)
        && global::Hyperfluid.Equality.Equal(Keys, other.Keys)
        && global::Hyperfluid.Equality.Equal(Version, other.Version)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Build));
        hash.Add(global::Hyperfluid.Equality.Hash(Edits));
        hash.Add(global::Hyperfluid.Equality.Hash(Keys));
        hash.Add(global::Hyperfluid.Equality.Hash(Version));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
