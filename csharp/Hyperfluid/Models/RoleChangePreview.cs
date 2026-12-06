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
/// What an edit of a role's permission bundle would do (ADR-0077 cycle 2,
/// D-C2-15).
/// </summary>
public sealed partial record RoleChangePreview
{
    /// <summary>
    /// The role holds no sensitive permission today and would after the edit.
    /// </summary>
    [JsonPropertyName("becomes_sensitive")]
    public required bool BecomesSensitive { get; init; }

    /// <summary>The <c>holders</c> property.</summary>
    [JsonPropertyName("holders")]
    public required RoleHolders Holders { get; init; }

    /// <summary>
    /// Holders that keep a removed permission through another allow.
    /// </summary>
    [JsonPropertyName("lose_elsewhere_held")]
    public required int LoseElsewhereHeld { get; init; }

    /// <summary>
    /// Saving the added permissions directly is refused
    /// (<c>DIRECT_CHANGE_NEEDS_REQUEST</c>): send a <c>role_change</c> request instead.
    /// </summary>
    [JsonPropertyName("needs_request")]
    public required bool NeedsRequest { get; init; }

    /// <summary>
    /// Open requests for the role that would then need the sensitive rule.
    /// </summary>
    [JsonPropertyName("open_requests_reclassified")]
    public required int OpenRequestsReclassified { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(RoleChangePreview? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(BecomesSensitive, other.BecomesSensitive)
        && global::Hyperfluid.Equality.Equal(Holders, other.Holders)
        && global::Hyperfluid.Equality.Equal(LoseElsewhereHeld, other.LoseElsewhereHeld)
        && global::Hyperfluid.Equality.Equal(NeedsRequest, other.NeedsRequest)
        && global::Hyperfluid.Equality.Equal(OpenRequestsReclassified, other.OpenRequestsReclassified)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(BecomesSensitive));
        hash.Add(global::Hyperfluid.Equality.Hash(Holders));
        hash.Add(global::Hyperfluid.Equality.Hash(LoseElsewhereHeld));
        hash.Add(global::Hyperfluid.Equality.Hash(NeedsRequest));
        hash.Add(global::Hyperfluid.Equality.Hash(OpenRequestsReclassified));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
