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
/// One line of the register: a request, or a change of access made outside one.
/// </summary>
public sealed partial record AccessRequestRegisterItem
{
    /// <summary>The <c>applied_at</c> property.</summary>
    [JsonPropertyName("applied_at")]
    public DateTimeOffset? AppliedAt { get; init; }

    /// <summary>
    /// Approvals that count.
    /// </summary>
    [JsonPropertyName("approvals")]
    public required int Approvals { get; init; }

    /// <summary>The <c>approvers</c> property.</summary>
    [JsonPropertyName("approvers")]
    public required IReadOnlyList<RegisterPerson> Approvers { get; init; }

    /// <summary>The <c>closure</c> property.</summary>
    [JsonPropertyName("closure")]
    public string? Closure { get; init; }

    /// <summary>The <c>created_at</c> property.</summary>
    [JsonPropertyName("created_at")]
    public required DateTimeOffset CreatedAt { get; init; }

    /// <summary>The <c>decided_at</c> property.</summary>
    [JsonPropertyName("decided_at")]
    public DateTimeOffset? DecidedAt { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required Guid Id { get; init; }

    /// <summary>
    /// The request kind, or the kind of direct change.
    /// </summary>
    [JsonPropertyName("kind")]
    public required string Kind { get; init; }

    /// <summary>
    /// The organization's name when the entry was recorded: it survives the
    /// organization's deletion.
    /// </summary>
    [JsonPropertyName("organization_name")]
    public string? OrganizationName { get; init; }

    /// <summary>The <c>payload</c> property.</summary>
    [JsonPropertyName("payload")]
    public RequestPayload? Payload { get; init; }

    /// <summary>The <c>person</c> property.</summary>
    [JsonPropertyName("person")]
    public RegisterPerson? Person { get; init; }

    /// <summary>The <c>required_approvals</c> property.</summary>
    [JsonPropertyName("required_approvals")]
    public int? RequiredApprovals { get; init; }

    /// <summary>The <c>route</c> property.</summary>
    [JsonPropertyName("route")]
    public required RegisterRoute Route { get; init; }

    /// <summary>The <c>rule_key</c> property.</summary>
    [JsonPropertyName("rule_key")]
    public string? RuleKey { get; init; }

    /// <summary>
    /// The request's state; absent for a direct change.
    /// </summary>
    [JsonPropertyName("state")]
    public string? State { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AccessRequestRegisterItem? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AppliedAt, other.AppliedAt)
        && global::Hyperfluid.Equality.Equal(Approvals, other.Approvals)
        && global::Hyperfluid.Equality.Equal(Approvers, other.Approvers)
        && global::Hyperfluid.Equality.Equal(Closure, other.Closure)
        && global::Hyperfluid.Equality.Equal(CreatedAt, other.CreatedAt)
        && global::Hyperfluid.Equality.Equal(DecidedAt, other.DecidedAt)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(Kind, other.Kind)
        && global::Hyperfluid.Equality.Equal(OrganizationName, other.OrganizationName)
        && global::Hyperfluid.Equality.Equal(Payload, other.Payload)
        && global::Hyperfluid.Equality.Equal(Person, other.Person)
        && global::Hyperfluid.Equality.Equal(RequiredApprovals, other.RequiredApprovals)
        && global::Hyperfluid.Equality.Equal(Route, other.Route)
        && global::Hyperfluid.Equality.Equal(RuleKey, other.RuleKey)
        && global::Hyperfluid.Equality.Equal(State, other.State)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AppliedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Approvals));
        hash.Add(global::Hyperfluid.Equality.Hash(Approvers));
        hash.Add(global::Hyperfluid.Equality.Hash(Closure));
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(DecidedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(Kind));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationName));
        hash.Add(global::Hyperfluid.Equality.Hash(Payload));
        hash.Add(global::Hyperfluid.Equality.Hash(Person));
        hash.Add(global::Hyperfluid.Equality.Hash(RequiredApprovals));
        hash.Add(global::Hyperfluid.Equality.Hash(Route));
        hash.Add(global::Hyperfluid.Equality.Hash(RuleKey));
        hash.Add(global::Hyperfluid.Equality.Hash(State));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
