// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class AuthorizationTest {

    @Test
    void checkAccess() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"action\":\"ontology:delete\",\"allowed\":true,\"resource_id\":\"sample\"}]");
        mock.client
                .authorization()
                .checkAccess(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.AccessCheckRequestBody.class,
                                "{\"checks\":[{\"action\":\"managed_postgresql_backup:delete\"}]}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/access/check"),
                mock.requests);
    }

    @Test
    void deleteOrganizationGrant() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .authorization()
                .deleteOrganizationGrant(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/grants/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void listOrganizationGroups() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"member_count\":-9007199254740993,\"name\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\"}]");
        mock.client
                .authorization()
                .listOrganizationGroups(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of("GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/groups"),
                mock.requests);
    }

    @Test
    void createOrganizationGroup() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"member_count\":-9007199254740993,\"name\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\"}");
        mock.client
                .authorization()
                .createOrganizationGroup(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.CreateGroupRequestBody.class,
                                "{\"name\":\"sample\"}"));
        assertEquals(
                List.of("POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/groups"),
                mock.requests);
    }

    @Test
    void retrieveOrganizationGroup() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"member_count\":-9007199254740993,\"name\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\"}");
        mock.client
                .authorization()
                .retrieveOrganizationGroup(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/groups/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void updateOrganizationGroup() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"member_count\":-9007199254740993,\"name\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\"}");
        mock.client
                .authorization()
                .updateOrganizationGroup(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.UpdateGroupRequestBody.class,
                                "{\"name\":\"sample\"}"));
        assertEquals(
                List.of(
                        "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/groups/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void deleteOrganizationGroup() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .authorization()
                .deleteOrganizationGroup(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/groups/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void listOrganizationGroupGrants() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"effect\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"principal_id\":\"00000000-0000-0000-0000-000000000000\",\"principal_type\":\"sample\"}]");
        mock.client
                .authorization()
                .listOrganizationGroupGrants(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/groups/3fa85f64-5717-4562-b3fc-2c963f66afa6/grants"),
                mock.requests);
    }

    @Test
    void createOrganizationGroupGrant() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"effect\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"principal_id\":\"00000000-0000-0000-0000-000000000000\",\"principal_type\":\"sample\"}");
        mock.client
                .authorization()
                .createOrganizationGroupGrant(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.CreateGrantRequestBody.class,
                                "{\"permission_id\":\"00000000-0000-0000-0000-000000000000\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/groups/3fa85f64-5717-4562-b3fc-2c963f66afa6/grants"),
                mock.requests);
    }

    @Test
    void listOrganizationGroupMembers() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"principal_id\":\"00000000-0000-0000-0000-000000000000\",\"principal_name\":\"sample\",\"principal_type\":\"sample\"}]");
        mock.client
                .authorization()
                .listOrganizationGroupMembers(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/groups/3fa85f64-5717-4562-b3fc-2c963f66afa6/members"),
                mock.requests);
    }

    @Test
    void createOrganizationGroupMember() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .authorization()
                .createOrganizationGroupMember(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.AddGroupMemberRequestBody.class,
                                "{\"principal_id\":\"00000000-0000-0000-0000-000000000000\",\"principal_type\":\"sample\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/groups/3fa85f64-5717-4562-b3fc-2c963f66afa6/members"),
                mock.requests);
    }

    @Test
    void deleteOrganizationGroupMember() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .authorization()
                .deleteOrganizationGroupMember(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "principal_type",
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/groups/3fa85f64-5717-4562-b3fc-2c963f66afa6/members/principal_type/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void updateOrganizationGroupRole() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .authorization()
                .updateOrganizationGroupRole(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/groups/3fa85f64-5717-4562-b3fc-2c963f66afa6/roles/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void deleteOrganizationGroupRole() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .authorization()
                .deleteOrganizationGroupRole(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/groups/3fa85f64-5717-4562-b3fc-2c963f66afa6/roles/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void listOrganizationOrganizationPolicies() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"action\":\"sample\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"requirements\":[{\"kind\":\"principal_attribute_equals\",\"key\":\"sample\",\"value\":\"sample\"}],\"resource_id\":\"sample\",\"resource_type\":\"sample\"}]");
        mock.client
                .authorization()
                .listOrganizationOrganizationPolicies(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/organization-policies"),
                mock.requests);
    }

    @Test
    void createOrganizationOrganizationPolicy() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"action\":\"sample\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"requirements\":[{\"kind\":\"principal_attribute_equals\",\"key\":\"sample\",\"value\":\"sample\"}],\"resource_id\":\"sample\",\"resource_type\":\"sample\"}");
        mock.client
                .authorization()
                .createOrganizationOrganizationPolicy(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.CreateOrganizationPolicyRequestBody.class,
                                "{\"action\":\"sample\",\"resource_id\":\"sample\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/organization-policies"),
                mock.requests);
    }

    @Test
    void deleteOrganizationOrganizationPolicy() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .authorization()
                .deleteOrganizationOrganizationPolicy(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/organization-policies/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void listOrganizationPrincipalGroups() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"member_count\":-9007199254740993,\"name\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\"}]");
        mock.client
                .authorization()
                .listOrganizationPrincipalGroups(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "principal_type",
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/principals/principal_type/3fa85f64-5717-4562-b3fc-2c963f66afa6/groups"),
                mock.requests);
    }

    @Test
    void listOrganizationPrincipalResolvedAccess() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"conditional\":false,\"effect\":\"sample\",\"permission_key\":\"sample\"}]");
        mock.client
                .authorization()
                .listOrganizationPrincipalResolvedAccess(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "principal_type",
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/principals/principal_type/3fa85f64-5717-4562-b3fc-2c963f66afa6/resolved-access"),
                mock.requests);
    }

    @Test
    void previewRoleChange() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"becomes_sensitive\":false,\"holders\":{\"groups\":-123456789,\"service_accounts\":-123456789,\"users\":-123456789,\"via_requests\":123456789},\"lose_elsewhere_held\":-2147483648,\"needs_request\":true,\"open_requests_reclassified\":-2147483648}");
        mock.client
                .authorization()
                .previewRoleChange(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/roles/3fa85f64-5717-4562-b3fc-2c963f66afa6/change-preview"),
                mock.requests);
    }

    @Test
    void listOrganizationServiceAccountGrants() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"effect\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"principal_id\":\"00000000-0000-0000-0000-000000000000\",\"principal_type\":\"sample\"}]");
        mock.client
                .authorization()
                .listOrganizationServiceAccountGrants(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/3fa85f64-5717-4562-b3fc-2c963f66afa6/grants"),
                mock.requests);
    }

    @Test
    void createOrganizationServiceAccountGrant() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"effect\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"principal_id\":\"00000000-0000-0000-0000-000000000000\",\"principal_type\":\"sample\"}");
        mock.client
                .authorization()
                .createOrganizationServiceAccountGrant(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.CreateGrantRequestBody.class,
                                "{\"permission_id\":\"00000000-0000-0000-0000-000000000000\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/3fa85f64-5717-4562-b3fc-2c963f66afa6/grants"),
                mock.requests);
    }

    @Test
    void updateOrganizationServiceAccountRole() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .authorization()
                .updateOrganizationServiceAccountRole(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/3fa85f64-5717-4562-b3fc-2c963f66afa6/roles/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void deleteOrganizationServiceAccountRole() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .authorization()
                .deleteOrganizationServiceAccountRole(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/3fa85f64-5717-4562-b3fc-2c963f66afa6/roles/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void listOrganizationUserGrants() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"effect\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"principal_id\":\"00000000-0000-0000-0000-000000000000\",\"principal_type\":\"sample\"}]");
        mock.client
                .authorization()
                .listOrganizationUserGrants(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/users/3fa85f64-5717-4562-b3fc-2c963f66afa6/grants"),
                mock.requests);
    }

    @Test
    void createOrganizationUserGrant() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"effect\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"principal_id\":\"00000000-0000-0000-0000-000000000000\",\"principal_type\":\"sample\"}");
        mock.client
                .authorization()
                .createOrganizationUserGrant(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.CreateGrantRequestBody.class,
                                "{\"permission_id\":\"00000000-0000-0000-0000-000000000000\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/users/3fa85f64-5717-4562-b3fc-2c963f66afa6/grants"),
                mock.requests);
    }

    @Test
    void listOrganizationUserRoleBindings() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"role_id\":\"00000000-0000-0000-0000-000000000000\",\"role_is_system\":true,\"role_name\":\"sample\",\"scope\":{\"type\":\"organization\"},\"source\":\"sample\"}]");
        mock.client
                .authorization()
                .listOrganizationUserRoleBindings(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/users/3fa85f64-5717-4562-b3fc-2c963f66afa6/role-bindings"),
                mock.requests);
    }

    @Test
    void listOrganizationUserRoles() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"is_system\":false,\"name\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}]");
        mock.client
                .authorization()
                .listOrganizationUserRoles(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/users/3fa85f64-5717-4562-b3fc-2c963f66afa6/roles"),
                mock.requests);
    }

    @Test
    void updateOrganizationUserRole() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .authorization()
                .updateOrganizationUserRole(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/users/3fa85f64-5717-4562-b3fc-2c963f66afa6/roles/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void deleteOrganizationUserRole() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .authorization()
                .deleteOrganizationUserRole(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/users/3fa85f64-5717-4562-b3fc-2c963f66afa6/roles/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void listPermissions() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"action\":\"sample\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"key\":\"sample\",\"resource_type\":\"sample\"}]");
        mock.client.authorization().listPermissions();
        assertEquals(List.of("GET /api/v1/permissions"), mock.requests);
    }

    @Test
    void listResourceFamilies() throws Exception {
        PerseidMock mock = new PerseidMock(200, "application/json", "[{\"family\":\"sample\"}]");
        mock.client.authorization().listResourceFamilies();
        assertEquals(List.of("GET /api/v1/resource-families"), mock.requests);
    }

    @Test
    void createRole() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"is_system\":false,\"name\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}");
        mock.client
                .authorization()
                .createRole(
                        PerseidMock.decode(
                                cloud.hyperfluid.models.CreateRoleRequestBody.class,
                                "{\"name\":\"sample\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"}"));
        assertEquals(List.of("POST /api/v1/roles"), mock.requests);
    }

    @Test
    void retrieveRole() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"is_system\":false,\"name\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}");
        mock.client
                .authorization()
                .retrieveRole(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of("GET /api/v1/roles/3fa85f64-5717-4562-b3fc-2c963f66afa6"), mock.requests);
    }

    @Test
    void updateRole() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"is_system\":false,\"name\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}");
        mock.client
                .authorization()
                .updateRole(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.UpdateRoleRequestBody.class,
                                "{\"name\":\"sample\"}"));
        assertEquals(
                List.of("PUT /api/v1/roles/3fa85f64-5717-4562-b3fc-2c963f66afa6"), mock.requests);
    }

    @Test
    void deleteRole() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .authorization()
                .deleteRole(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of("DELETE /api/v1/roles/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void listRolePermissions() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"action\":\"sample\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"key\":\"sample\",\"resource_type\":\"sample\"}]");
        mock.client
                .authorization()
                .listRolePermissions(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of("GET /api/v1/roles/3fa85f64-5717-4562-b3fc-2c963f66afa6/permissions"),
                mock.requests);
    }

    @Test
    void updateRolePermissions() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .authorization()
                .updateRolePermissions(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.SetRolePermissionsRequestBody.class,
                                "{\"permission_ids\":[\"00000000-0000-0000-0000-000000000000\"]}"));
        assertEquals(
                List.of("PUT /api/v1/roles/3fa85f64-5717-4562-b3fc-2c963f66afa6/permissions"),
                mock.requests);
    }

    @Test
    void updateRolePermission() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .authorization()
                .updateRolePermission(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "POST /api/v1/roles/3fa85f64-5717-4562-b3fc-2c963f66afa6/permissions/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void deleteRolePermission() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .authorization()
                .deleteRolePermission(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/roles/3fa85f64-5717-4562-b3fc-2c963f66afa6/permissions/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }
}
