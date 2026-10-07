// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="AuditLogsApi.GetAuditLogHandlerAsync"/>.</summary>
public sealed record AuditLogsGetAuditLogHandlerOptions
{
    /// <summary>
    /// <c>query</c> or <c>event</c>; anything else is a 400
    /// </summary>
    public string? Kind { get; init; }

    /// <summary>
    /// <c>trino</c> | <c>s3-gateway</c> | <c>console</c> | a data-dock type; unknown matches nothing, empty is a 400
    /// </summary>
    public string? Source { get; init; }

    /// <summary>
    /// Actor, as a console user id (not an OIDC subject)
    /// </summary>
    public Guid? UserId { get; init; }

    /// <summary>
    /// Actor, as a console service_accounts id; ignored if <c>user_id</c> is also set
    /// </summary>
    public Guid? ServiceAccountId { get; init; }

    /// <summary>
    /// Actor: all of the platform's own provisioned clients in this org; ignored if <c>user_id</c> or <c>service_account_id</c> is set
    /// </summary>
    public bool? Platform { get; init; }

    /// <summary>
    /// Start of the time window (ISO 8601)
    /// </summary>
    public string? From { get; init; }

    /// <summary>
    /// End of the time window (ISO 8601)
    /// </summary>
    public string? To { get; init; }

    /// <summary>
    /// Zero-based page index (default 0)
    /// </summary>
    public long? Page { get; init; }

    /// <summary>
    /// Page size (default 50, clamped to 1..=200)
    /// </summary>
    public long? Limit { get; init; }
}
