// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="ManagedPostgresqlIdentityLoginApi.RevokeManagedPostgresqlTemporaryPasswordAsync"/>.</summary>
public sealed record ManagedPostgresqlIdentityLoginRevokeManagedPostgresqlTemporaryPasswordOptions
{
    /// <summary>
    /// Only the one asked for with this <c>password_id</c>. Whichever there is when
    /// absent.
    /// </summary>
    public Guid? PasswordId { get; init; }
}
