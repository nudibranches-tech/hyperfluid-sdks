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
/// What the top-bar button of a member shows. Counts only: nothing here names a
/// requester, a reason or an approver.
/// </summary>
public sealed partial record AccessRequestSummary
{
    /// <summary>
    /// Access written by the caller's requests that ends within 7 days, soonest
    /// first.
    /// </summary>
    [JsonPropertyName("ending_soon")]
    public required IReadOnlyList<EndingAccessRef> EndingSoon { get; init; }

    /// <summary>
    /// Requests the caller opened that are not finished.
    /// </summary>
    [JsonPropertyName("mine_open")]
    public required int MineOpen { get; init; }

    /// <summary>
    /// When any request the caller opened last changed: the console compares it
    /// with the last time they looked.
    /// </summary>
    [JsonPropertyName("mine_updated_at")]
    public DateTimeOffset? MineUpdatedAt { get; init; }

    /// <summary>
    /// Open requests of other members the caller could decide.
    /// </summary>
    [JsonPropertyName("to_review")]
    public required int ToReview { get; init; }

    /// <summary>
    /// Of those, the ones that expire within 48 hours.
    /// </summary>
    [JsonPropertyName("to_review_closing_soon")]
    public required int ToReviewClosingSoon { get; init; }

    /// <summary>
    /// Open requests on a scope the caller can grant on (<c>grant:create</c>
    /// covering it) that they are not eligible to decide, so someone with more
    /// access has to. Zero for a caller who cannot grant there; never names
    /// that someone.
    /// </summary>
    [JsonPropertyName("to_review_hidden_need_owner")]
    public required int ToReviewHiddenNeedOwner { get; init; }

    /// <summary>
    /// Of those, the ones under the stricter rule of sensitive access.
    /// </summary>
    [JsonPropertyName("to_review_sensitive")]
    public required int ToReviewSensitive { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AccessRequestSummary? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(EndingSoon, other.EndingSoon)
        && global::Hyperfluid.Equality.Equal(MineOpen, other.MineOpen)
        && global::Hyperfluid.Equality.Equal(MineUpdatedAt, other.MineUpdatedAt)
        && global::Hyperfluid.Equality.Equal(ToReview, other.ToReview)
        && global::Hyperfluid.Equality.Equal(ToReviewClosingSoon, other.ToReviewClosingSoon)
        && global::Hyperfluid.Equality.Equal(ToReviewHiddenNeedOwner, other.ToReviewHiddenNeedOwner)
        && global::Hyperfluid.Equality.Equal(ToReviewSensitive, other.ToReviewSensitive)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(EndingSoon));
        hash.Add(global::Hyperfluid.Equality.Hash(MineOpen));
        hash.Add(global::Hyperfluid.Equality.Hash(MineUpdatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(ToReview));
        hash.Add(global::Hyperfluid.Equality.Hash(ToReviewClosingSoon));
        hash.Add(global::Hyperfluid.Equality.Hash(ToReviewHiddenNeedOwner));
        hash.Add(global::Hyperfluid.Equality.Hash(ToReviewSensitive));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
