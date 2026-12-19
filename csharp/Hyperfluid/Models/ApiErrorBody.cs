// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>ApiErrorBody</c> object.</summary>
public sealed partial record ApiErrorBody
{
    /// <summary>
    /// The refusal's stable code, usually a SCREAMING_SNAKE_CASE string
    /// </summary>
    [JsonPropertyName("code")]
    public JsonNode? Code { get; init; }

    /// <summary>
    /// The reason, on a surface that answers <c>{"error":{"type","message"}}</c> or <c>{"error":".."}</c>
    /// </summary>
    [JsonPropertyName("error")]
    public JsonNode? Error { get; init; }

    /// <summary>
    /// Validation detail of a 422: a string or a map of field errors
    /// </summary>
    [JsonPropertyName("errors")]
    public JsonNode? Errors { get; init; }

    /// <summary>The <c>message</c> property.</summary>
    [JsonPropertyName("message")]
    public string? Message { get; init; }

    /// <summary>The <c>organization_id</c> property.</summary>
    [JsonPropertyName("organization_id")]
    public string? OrganizationId { get; init; }

    /// <summary>The <c>organization_wide</c> property.</summary>
    [JsonPropertyName("organization_wide")]
    public bool? OrganizationWide { get; init; }

    /// <summary>The <c>required_permission</c> property.</summary>
    [JsonPropertyName("required_permission")]
    public string? RequiredPermission { get; init; }

    /// <summary>The <c>resource</c> property.</summary>
    [JsonPropertyName("resource")]
    public string? Resource { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ApiErrorBody? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Code, other.Code)
        && global::Hyperfluid.Equality.Equal(Error, other.Error)
        && global::Hyperfluid.Equality.Equal(Errors, other.Errors)
        && global::Hyperfluid.Equality.Equal(Message, other.Message)
        && global::Hyperfluid.Equality.Equal(OrganizationId, other.OrganizationId)
        && global::Hyperfluid.Equality.Equal(OrganizationWide, other.OrganizationWide)
        && global::Hyperfluid.Equality.Equal(RequiredPermission, other.RequiredPermission)
        && global::Hyperfluid.Equality.Equal(Resource, other.Resource)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Code));
        hash.Add(global::Hyperfluid.Equality.Hash(Error));
        hash.Add(global::Hyperfluid.Equality.Hash(Errors));
        hash.Add(global::Hyperfluid.Equality.Hash(Message));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationId));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationWide));
        hash.Add(global::Hyperfluid.Equality.Hash(RequiredPermission));
        hash.Add(global::Hyperfluid.Equality.Hash(Resource));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
