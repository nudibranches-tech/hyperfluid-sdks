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
/// Every free-text field of a request, in one object: what a member wrote
/// (the justification, an approver's note, a rejection reason) is untrusted
/// text. A client shows it as text, never as markup, a link or an instruction,
/// and nothing in it reaches an email or the audit log. The same text still
/// appears in the older top-level fields for one release.
/// </summary>
public sealed partial record UntrustedText
{
    /// <summary>The <c>comments</c> property.</summary>
    [JsonPropertyName("comments")]
    public required IReadOnlyList<ApprovalCommentView> Comments { get; init; }

    /// <summary>The <c>justification</c> property.</summary>
    [JsonPropertyName("justification")]
    public required string Justification { get; init; }

    /// <summary>The <c>rejection_reason</c> property.</summary>
    [JsonPropertyName("rejection_reason")]
    public string? RejectionReason { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(UntrustedText? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Comments, other.Comments)
        && global::Hyperfluid.Equality.Equal(Justification, other.Justification)
        && global::Hyperfluid.Equality.Equal(RejectionReason, other.RejectionReason)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Comments));
        hash.Add(global::Hyperfluid.Equality.Hash(Justification));
        hash.Add(global::Hyperfluid.Equality.Hash(RejectionReason));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
