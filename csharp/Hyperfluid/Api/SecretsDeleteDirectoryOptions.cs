// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json.Nodes;
using Hyperfluid.Models;

namespace Hyperfluid;

/// <summary>Query and header parameters of <see cref="SecretsApi.DeleteDirectoryAsync"/>; the <c>required</c> ones must be set.</summary>
public sealed record SecretsDeleteDirectoryOptions
{
    /// <summary>
    /// The hierarchical prefix whose secrets should be deleted. Must be
    /// non-empty and end with <c>/</c> (e.g. <c>my-app/staging/</c>). Deletion is
    /// recursive: every secret whose name starts with this prefix is removed.
    /// </summary>
    public required string Prefix { get; init; }
}
