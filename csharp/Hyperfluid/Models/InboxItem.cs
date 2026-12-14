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
/// One thing that waits on a person.
/// </summary>
public sealed partial record InboxItem
{
    /// <summary>The <c>approval</c> property.</summary>
    [JsonPropertyName("approval")]
    public InboxApproval? Approval { get; init; }

    /// <summary>The <c>change</c> property.</summary>
    [JsonPropertyName("change")]
    public InboxChange? Change { get; init; }

    /// <summary>
    /// The Examples failing, on a <c>failing</c> row about the product's Spec.
    /// </summary>
    [JsonPropertyName("failing_examples")]
    public int? FailingExamples { get; init; }

    /// <summary>
    /// The person whose step asked for it (who submitted, who put it on Staging…); absent when
    /// nothing records one.
    /// </summary>
    [JsonPropertyName("from")]
    public Guid? From { get; init; }

    /// <summary>The <c>kind</c> property.</summary>
    [JsonPropertyName("kind")]
    public required InboxKind Kind { get; init; }

    /// <summary>
    /// The caller is among them.
    /// </summary>
    [JsonPropertyName("mine")]
    public required bool Mine { get; init; }

    /// <summary>The <c>product_id</c> property.</summary>
    [JsonPropertyName("product_id")]
    public required Guid ProductId { get; init; }

    /// <summary>The <c>product_name</c> property.</summary>
    [JsonPropertyName("product_name")]
    public required string ProductName { get; init; }

    /// <summary>The <c>release</c> property.</summary>
    [JsonPropertyName("release")]
    public ReleaseRef? Release { get; init; }

    /// <summary>
    /// Since when it waits; absent when nothing records it.
    /// </summary>
    [JsonPropertyName("since")]
    public DateTimeOffset? Since { get; init; }

    /// <summary>The <c>step</c> property.</summary>
    [JsonPropertyName("step")]
    public required NextStep Step { get; init; }

    /// <summary>
    /// Who must act.
    /// </summary>
    [JsonPropertyName("who")]
    public required IReadOnlyList<Assignee> Who { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(InboxItem? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Approval, other.Approval)
        && global::Hyperfluid.Equality.Equal(Change, other.Change)
        && global::Hyperfluid.Equality.Equal(FailingExamples, other.FailingExamples)
        && global::Hyperfluid.Equality.Equal(From, other.From)
        && global::Hyperfluid.Equality.Equal(Kind, other.Kind)
        && global::Hyperfluid.Equality.Equal(Mine, other.Mine)
        && global::Hyperfluid.Equality.Equal(ProductId, other.ProductId)
        && global::Hyperfluid.Equality.Equal(ProductName, other.ProductName)
        && global::Hyperfluid.Equality.Equal(Release, other.Release)
        && global::Hyperfluid.Equality.Equal(Since, other.Since)
        && global::Hyperfluid.Equality.Equal(Step, other.Step)
        && global::Hyperfluid.Equality.Equal(Who, other.Who)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Approval));
        hash.Add(global::Hyperfluid.Equality.Hash(Change));
        hash.Add(global::Hyperfluid.Equality.Hash(FailingExamples));
        hash.Add(global::Hyperfluid.Equality.Hash(From));
        hash.Add(global::Hyperfluid.Equality.Hash(Kind));
        hash.Add(global::Hyperfluid.Equality.Hash(Mine));
        hash.Add(global::Hyperfluid.Equality.Hash(ProductId));
        hash.Add(global::Hyperfluid.Equality.Hash(ProductName));
        hash.Add(global::Hyperfluid.Equality.Hash(Release));
        hash.Add(global::Hyperfluid.Equality.Hash(Since));
        hash.Add(global::Hyperfluid.Equality.Hash(Step));
        hash.Add(global::Hyperfluid.Equality.Hash(Who));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
